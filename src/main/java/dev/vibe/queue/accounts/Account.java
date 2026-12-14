package dev.vibe.queue.accounts;

import dev.vibe.queue.counters.Counter;
import dev.vibe.queue.utils.model.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;
import java.util.UUID;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Account extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private AccountRole role;

    private String profileUrl;
    private boolean disabled;
    private boolean deleted;

    @OneToMany(mappedBy = "account")
    private List<Counter> counters;

}
