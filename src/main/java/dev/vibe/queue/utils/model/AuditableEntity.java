package dev.vibe.queue.utils.model;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@MappedSuperclass
@EntityListeners(AuditableEntity.class)
public abstract class AuditableEntity {

    private UUID createdBy;
    private Instant createdAt;

    private UUID updatedBy;
    private Instant updatedAt;

}
