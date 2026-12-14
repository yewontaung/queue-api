package dev.vibe.queue.counters;

import dev.vibe.queue.accounts.Account;
import dev.vibe.queue.utils.model.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.UUID;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Counter extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private int limit;
    private boolean open;

    @ManyToOne
    private Account account;
}
