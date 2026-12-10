package com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable Value Object representing a storage capacity mass quantity with its measurement unit.
 *
 * <p>Enforces non-negativity, exact representation with up to 2 decimal places (trailing zeros allowed),
 * maximum precision of {@code DECIMAL(15,2)} without rounding invalid values, and scale-independent
 * equality and hashCode semantics.</p>
 *
 * @param amount the storage capacity quantity ({@code >= 0.00}, up to 2 decimal places, representable in {@code DECIMAL(15,2)})
 * @param unit   the measurement unit ({@link StorageCapacityUnit#KG} or {@link StorageCapacityUnit#TON})
 * @author Matthewnhfe
 */
public record StorageCapacity(BigDecimal amount, StorageCapacityUnit unit) {

    private static final BigDecimal MAX_DECIMAL_15_2 = new BigDecimal("9999999999999.99");

    /**
     * Compact constructor enforcing all domain invariants for {@link StorageCapacity}.
     */
    public StorageCapacity {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("validation.storage-capacity.amount.non-negative");
        }
        if (unit == null) {
            throw new IllegalArgumentException("validation.storage-capacity.unit.invalid");
        }
        BigDecimal normalized = amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : amount.stripTrailingZeros();
        if (normalized.scale() > 2 || amount.compareTo(MAX_DECIMAL_15_2) > 0) {
            throw new IllegalArgumentException("validation.storage-capacity.amount.scale");
        }
    }

    /**
     * Convenience constructor accepting unit as a string.
     *
     * @param amount storage capacity amount
     * @param unit   unit string ({@code KG} or {@code TON})
     */
    public StorageCapacity(BigDecimal amount, String unit) {
        this(amount, StorageCapacityUnit.from(unit));
    }

    /**
     * Subtracts another {@link StorageCapacity} instance from this instance, returning a new immutable {@link StorageCapacity}.
     *
     * @param other the storage capacity amount to subtract
     * @return new {@link StorageCapacity} instance with the subtracted amount
     * @throws IllegalArgumentException if {@code other} is null, uses a different unit, or results in a negative amount
     */
    public StorageCapacity subtract(StorageCapacity other) {
        if (other == null) {
            throw new IllegalArgumentException("validation.storage-capacity.amount.non-negative");
        }
        if (this.unit != other.unit) {
            throw new IllegalArgumentException("error.storage-capacity-unit-mismatch.message");
        }
        BigDecimal remaining = this.amount.subtract(other.amount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("error.insufficient-storage-capacity.message");
        }
        return new StorageCapacity(remaining, this.unit);
    }

    /**
     * Checks whether this storage capacity amount is strictly greater than zero.
     *
     * @return {@code true} if {@code amount > 0}
     */
    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }

    /**
     * Scale-independent equality: two {@link StorageCapacity} instances are equal if they have
     * the same numeric amount and unit regardless of trailing decimal zeros.
     *
     * @param obj the object to compare
     * @return {@code true} if numerically equal with the same unit
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StorageCapacity other)) {
            return false;
        }
        return this.unit == other.unit && this.amount.compareTo(other.amount) == 0;
    }

    /**
     * Consistent scale-independent hash code matching {@link #equals(Object)}.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        BigDecimal normalized = amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : amount.stripTrailingZeros();
        return Objects.hash(normalized, unit);
    }
}
