package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.valueobjects.RoomStatus;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * REST resource representing a cold room.
 *
 * @param id                cold room identifier
 * @param roomCode          unique cold room code ({@code CC-XXXXXX})
 * @param locationCode      logistics center location code
 * @param availableCapacity available storage capacity for new bookings
 * @param activeBookingId   active storage booking ID occupying the reception dock (nullable)
 * @param roomStatus        dynamically calculated availability status
 * @author Matthewnhfe
 */
@Schema(description = "Cold room representation")
public record ColdRoomResource(
        @Schema(description = "Cold room ID", example = "1")
        Long id,
        @Schema(description = "Unique cold room code", example = "CC-420001")
        String roomCode,
        @Schema(description = "Location code", example = "LIM01")
        String locationCode,
        @Schema(description = "Available storage capacity for new bookings")
        StorageCapacityResource availableCapacity,
        @Schema(description = "Active storage booking ID occupying the reception dock (null if free)", nullable = true, example = "null")
        Long activeBookingId,
        @Schema(description = "Dynamically calculated cold room status", example = "AVAILABLE")
        RoomStatus roomStatus
) {
}
