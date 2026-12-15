package dev.vibe.queue.tickets;

import dev.vibe.queue.counters.Counter;
import dev.vibe.queue.utils.model.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.UUID;


@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Ticket extends AuditableEntity {

    @EmbeddedId
    private TicketPk pk;
    @Column(nullable = false)
    private String prefix;
    @Column(nullable = false)
    private UUID creationId;
    @Column(nullable = false)
    private String name;
    private String phone;

    @Column(nullable = false)
    private boolean skipped;
    @Column(nullable = false)
    private boolean cancelled;
    @Column(nullable = false)
    private boolean isCurrent;
    @Column(nullable = false)
    private boolean served;

    @ManyToOne
    @MapsId("counterId")
    @JoinColumn(insertable = false, updatable = false)
    private Counter counter;

    public String getCode() {
        return "%s %d".formatted(this.prefix, this.pk.getCodeNo());
    }
}
