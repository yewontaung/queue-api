package dev.vibe.queue.tickets;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public record TicketItem(
        String prefix,
        String codeNo,
        boolean skipped,
        boolean cancelled,
        boolean isCurrent
) {
    public static void select(CriteriaBuilder cb, CriteriaQuery<TicketItem> query, Root<Ticket> root) {
        query.select(
                cb.construct(TicketItem.class,
                        root.get(Ticket_.prefix),
                        root.get(Ticket_.pk).get(TicketPk_.codeNo),
                        root.get(Ticket_.skipped),
                        root.get(Ticket_.cancelled),
                        root.get(Ticket_.isCurrent))
        );
    }
}
