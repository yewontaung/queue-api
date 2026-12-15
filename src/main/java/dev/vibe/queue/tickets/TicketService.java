package dev.vibe.queue.tickets;

import dev.vibe.queue.utils.model.ModificationResult;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.BiFunction;

@Service
@RequiredArgsConstructor
class TicketService {

    private final TicketRepo ticketRepo;

    @Transactional
    ModificationResult<UUID> create(TicketForm form) {
        return null;
    }

    @Transactional(readOnly = true)
    TicketDetail findDetailByCode(String code) {
        var codeNo = getCodeNoFromCode(code);
        var ticket = ticketRepo.findByCodeNo(codeNo).orElseThrow();

        BiFunction<CriteriaBuilder, QueueDirection, CriteriaQuery<Long>> aheadOrBehindCountFunc = (cb, direction) -> {
            var query = cb.createQuery(Long.class);
            var root = query.from(Ticket.class);

            query.select(cb.count(root));
            query.where(aheadOrBehindPredicates(cb, root, ticket, direction));

            return query;
        };

        var ahead = ticketRepo.count(cb -> aheadOrBehindCountFunc.apply(cb, QueueDirection.AHEAD));
        var behind = ticketRepo.count(cb -> aheadOrBehindCountFunc.apply(cb, QueueDirection.BEHIND));

        return TicketDetail.builder()
                .counterId(ticket.getPk().getCounterId())
                .prefix(ticket.getPrefix())
                .codeNo(ticket.getPk().getCodeNo())
                .code(ticket.getCode())
                .name(ticket.getName())
                .phone(ticket.getPhone())
                .isCurrent(ticket.isCurrent())
                .cancelled(ticket.isCancelled())
                .skipped(ticket.isSkipped())
                .ahead(ahead)
                .behind(behind)
                .position(ahead + 1)
                .build();
    }

    @Transactional(readOnly = true)
    TicketPositionResponse findPositionByCode(String code) {
        var codeNo = getCodeNoFromCode(code);
        var ticket = ticketRepo.findByCodeNo(codeNo).orElseThrow();
        BiFunction<CriteriaBuilder, QueueDirection, CriteriaQuery<TicketItem>> aheadOrBehindTicketsFunc = (cb, direction) -> {
            var query = cb.createQuery(TicketItem.class);
            var root = query.from(Ticket.class);

            TicketItem.select(cb, query, root);
            query.where(aheadOrBehindPredicates(cb, root, ticket, direction));
            query.orderBy(
                    cb.desc(root.get(Ticket_.createdAt)),
                    cb.desc(root.get(Ticket_.pk).get(TicketPk_.codeNo))
            );

            return query;
        };

        var aheadTickets = ticketRepo.search(cb -> aheadOrBehindTicketsFunc.apply(cb, QueueDirection.AHEAD), 5);
        var behindTickets = ticketRepo.search(cb -> aheadOrBehindTicketsFunc.apply(cb, QueueDirection.BEHIND), 5);

        return new TicketPositionResponse(
                aheadTickets,
                behindTickets
        );
    }

    private String getCodeNoFromCode(String code) {
        return code.split(" ")[1];
    }

    private List<Predicate> aheadOrBehindPredicates(CriteriaBuilder cb, Root<Ticket> root, Ticket ticket, QueueDirection direction) {
        var predicates = new ArrayList<Predicate>();

        predicates.add(cb.equal(root.get(Ticket_.pk).get(TicketPk_.counterId), ticket.getPk().getCounterId()));

        predicates.add(cb.isFalse(root.get(Ticket_.skipped)));
        predicates.add(cb.isFalse(root.get(Ticket_.cancelled)));
        predicates.add(cb.isFalse(root.get(Ticket_.served)));

        predicates.add(
                switch (direction) {
                    case AHEAD -> cb.or(
                            cb.lessThan(root.get(Ticket_.createdAt), ticket.getCreatedAt()),
                            cb.and(
                                    cb.equal(root.get(Ticket_.createdAt), ticket.getCreatedAt()),
                                    cb.lessThan(root.get(Ticket_.pk).get(TicketPk_.codeNo), ticket.getPk().getCodeNo())
                            )
                    );
                    case BEHIND -> cb.or(
                            cb.greaterThan(root.get(Ticket_.createdAt), ticket.getCreatedAt()),
                            cb.and(
                                    cb.equal(root.get(Ticket_.createdAt), ticket.getCreatedAt()),
                                    cb.greaterThan(root.get(Ticket_.pk).get(TicketPk_.codeNo), ticket.getPk().getCodeNo())
                            )
                    );
                }
        );

        return predicates;
    }

    private enum QueueDirection {
        AHEAD, BEHIND
    }

}
