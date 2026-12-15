package dev.vibe.queue.tickets;

import dev.vibe.queue.utils.model.BaseRepository;

import java.util.Optional;

interface TicketRepo extends BaseRepository<Ticket, TicketPk> {

    Optional<Ticket> findByCodeNo(String codeNo);

}
