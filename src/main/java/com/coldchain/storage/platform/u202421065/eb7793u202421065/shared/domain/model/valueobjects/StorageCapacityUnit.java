package com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects;

/**
 * Supported mass measurement units for {@link StorageCapacity}.
 *
 * @author Matthewnhfe
 */
public enum StorageCapacityUnit {
    KG,
    TON;

    /**
     * Parses a unit string (case-insensitive) into a {@link StorageCapacityUnit}.
     *
     * @param value unit string ({@code KG} or {@code TON})
     * @return parsed {@link StorageCapacityUnit}
     * @throws IllegalArgumentException if null, blank, or unsupported
     */
    public static StorageCapacityUnit from(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.storage-capacity.unit.invalid");
        }
        return switch (value.trim().toUpperCase()) {
            case "KG" -> KG;
            case "TON" -> TON;
            default -> throw new IllegalArgumentException("validation.storage-capacity.unit.invalid");
        };
    }
}
