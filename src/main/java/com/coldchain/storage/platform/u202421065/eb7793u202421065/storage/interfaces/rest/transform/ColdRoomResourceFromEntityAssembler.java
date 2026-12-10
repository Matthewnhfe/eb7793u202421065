package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.interfaces.rest.resources.StorageCapacityResource;

/**
 * Assembler transforming {@link ColdRoom} domain aggregates into {@link ColdRoomResource}.
 *
 * @author Matthewnhfe
 */
public final class ColdRoomResourceFromEntityAssembler {

    private ColdRoomResourceFromEntityAssembler() {
    }

    /**
     * Converts a {@link ColdRoom} aggregate into a {@link ColdRoomResource}.
     *
     * @param entity the cold room aggregate
     * @return the REST resource
     */
    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                new StorageCapacityResource(entity.getAvailableCapacity().amount(), entity.getAvailableCapacity().unit()),
                entity.getActiveBookingId(),
                entity.getRoomStatus()
        );
    }
}
