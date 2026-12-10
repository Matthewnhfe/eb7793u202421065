package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects.StorageCapacityUnit;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * REST resource representing a storage capacity mass quantity and unit.
 *
 * @param amount storage capacity amount as a number
 * @param unit   storage capacity unit ({@code KG} or {@code TON})
 * @author Matthewnhfe
 */
@Schema(description = "Storage capacity amount and measurement unit")
public record StorageCapacityResource(
        @Schema(description = "Storage capacity amount (non-negative, up to 2 decimals)", example = "12000")
        BigDecimal amount,
        @Schema(description = "Measurement unit", example = "KG", allowableValues = {"KG", "TON"})
        StorageCapacityUnit unit
) {
}
