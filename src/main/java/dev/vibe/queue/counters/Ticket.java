package dev.vibe.queue.counters;

import dev.vibe.queue.utils.model.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(name = "uk_ticket_counter_date_token", columnNames = {"counter_id", "service_date", "token_number"}),
        @UniqueConstraint(name = "uk_ticket_counter_date_idempotency", columnNames = {"counter_id", "service_date", "idempotency_key"})
})
@EqualsAndHashCode(callSuper = false)
public class Ticket extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "counter_id", nullable = false)
    private Counter counter;

    @Column(name = "service_date", nullable = false)
    private LocalDate serviceDate;

    @Column(name = "token_number", nullable = false)
    private int tokenNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TicketStatus status = TicketStatus.WAITING;

    @Column(name = "idempotency_key", length = 128)
    private String idempotencyKey;
}
