package dev.vibe.queue.tickets;

import lombok.Builder;

import java.util.UUID;

@Builder
record TicketDetail(
        UUID counterId,
        long codeNo,
        String prefix,
        String name,
        String phone,
        String code,
        boolean skipped,
        boolean cancelled,
        boolean isCurrent,

        long position,
        long ahead,
        long behind
) {
}
