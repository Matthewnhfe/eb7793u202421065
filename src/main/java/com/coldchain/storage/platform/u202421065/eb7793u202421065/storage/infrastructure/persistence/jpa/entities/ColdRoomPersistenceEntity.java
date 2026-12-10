package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for {@code ColdRoom}.
 *
 * <p>Uses {@link AuditableAbstractPersistenceEntity} for {@code id}, {@code createdAt}, and {@code updatedAt},
 * and {@link Version} for optimistic locking.</p>
 *
 * @author Matthewnhfe
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cold_rooms")
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, unique = true, length = 16)
    private String roomCode;

    @Column(nullable = false, length = 32)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_capacity_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_capacity_unit", nullable = false, length = 10))
    })
    private StorageCapacityPersistenceEmbeddable availableCapacity;

    @Column(nullable = true)
    private Long activeBookingId;

    @Version
    @Column(nullable = false)
    private Long version;
}
