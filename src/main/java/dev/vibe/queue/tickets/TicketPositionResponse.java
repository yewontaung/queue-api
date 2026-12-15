package dev.vibe.queue.tickets;

import java.util.List;

record TicketPositionResponse(
        List<TicketItem> aheadTickets,
        List<TicketItem> behindTickets
) {
}
