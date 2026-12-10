package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.valueobjects.RoomStatus;
import lombok.Getter;

import java.util.regex.Pattern;

/**
 * Domain Aggregate Root representing a ColdChain cold storage room.
 *
 * <p>Room availability ({@link RoomStatus}) is calculated dynamically and never persisted:
 * {@link RoomStatus#AVAILABLE} when {@code availableCapacity.amount > 0.00} and {@code activeBookingId == null};
 * {@link RoomStatus#UNAVAILABLE} otherwise.</p>
 *
 * @author Matthewnhfe
 */
@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {

    private static final Pattern ROOM_CODE_PATTERN = Pattern.compile("^CC-\\d{6}$");

    private final Long id;
    private final String roomCode;
    private final String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    /**
     * Creates a new {@link ColdRoom} aggregate instance.
     *
     * @param id                persistence identifier (nullable before persistence)
     * @param roomCode          unique cold room code ({@code CC-XXXXXX})
     * @param locationCode      logistics center location code
     * @param availableCapacity available storage capacity for new bookings
     * @param activeBookingId   active booking occupying the reception dock (nullable)
     */
    public ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        if (roomCode == null || !ROOM_CODE_PATTERN.matcher(roomCode).matches()) {
            throw new IllegalArgumentException("validation.cold-room.code.invalid");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("validation.cold-room.location.required");
        }
        if (availableCapacity == null) {
            throw new IllegalArgumentException("validation.storage-capacity.amount.non-negative");
        }
        this.id = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = availableCapacity;
        this.activeBookingId = activeBookingId;
    }

    /**
     * Creates a new unpersisted {@link ColdRoom} with no active booking.
     *
     * @param roomCode          unique cold room code ({@code CC-XXXXXX})
     * @param locationCode      logistics center location code
     * @param availableCapacity initial available storage capacity
     */
    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity) {
        this(null, roomCode, locationCode, availableCapacity, null);
    }

    /**
     * Dynamically calculates the cold room's availability status.
     *
     * @return {@link RoomStatus#AVAILABLE} if available capacity is positive and no active booking exists, else {@link RoomStatus#UNAVAILABLE}
     */
    public RoomStatus getRoomStatus() {
        return availableCapacity.isPositive() && activeBookingId == null
                ? RoomStatus.AVAILABLE
                : RoomStatus.UNAVAILABLE;
    }

    /**
     * Checks whether the cold room is eligible for a new storage booking.
     *
     * @return {@code true} only when {@link #getRoomStatus()} is {@link RoomStatus#AVAILABLE}
     */
    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }
}
