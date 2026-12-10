package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.embeddables;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects.StorageCapacityUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * JPA embeddable representing {@link StorageCapacity} persistence columns.
 *
 * @author Matthewnhfe
 */
@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class StorageCapacityPersistenceEmbeddable {

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StorageCapacityUnit unit;

    /**
     * Creates a new {@link StorageCapacityPersistenceEmbeddable}.
     *
     * @param amount storage capacity amount
     * @param unit   storage capacity unit
     */
    public StorageCapacityPersistenceEmbeddable(BigDecimal amount, StorageCapacityUnit unit) {
        this.amount = amount;
        this.unit = unit;
    }

    /**
     * Maps a {@link StorageCapacity} domain value object to its persistence embeddable.
     *
     * @param storageCapacity domain value object
     * @return persistence embeddable
     */
    public static StorageCapacityPersistenceEmbeddable fromDomain(StorageCapacity storageCapacity) {
        return new StorageCapacityPersistenceEmbeddable(storageCapacity.amount(), storageCapacity.unit());
    }

    /**
     * Converts this embeddable back into a {@link StorageCapacity} domain value object.
     *
     * @return domain {@link StorageCapacity}
     */
    public StorageCapacity toDomain() {
        return new StorageCapacity(amount, unit);
    }
}
