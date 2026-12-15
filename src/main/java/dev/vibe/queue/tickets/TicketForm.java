package dev.vibe.queue.tickets;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

record TicketForm(
        @NotNull(message = "Please add counter id.")
        UUID counterId,
        String name,
        String phone,
        UUID creationId
) {
}
