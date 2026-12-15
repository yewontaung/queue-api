package dev.vibe.queue.tickets;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.util.UUID;

@Data
@Embeddable
public class TicketPk {

    @Column(nullable = false)
    private UUID counterId;
    @Column(nullable = false)
    private long codeNo;
}
