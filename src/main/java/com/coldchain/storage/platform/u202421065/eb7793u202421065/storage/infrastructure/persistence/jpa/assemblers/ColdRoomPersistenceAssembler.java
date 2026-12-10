package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

/**
 * Assembler mapping between {@link ColdRoom} domain aggregates and {@link ColdRoomPersistenceEntity}.
 *
 * @author Matthewnhfe
 */
public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    /**
     * Maps a {@link ColdRoom} domain aggregate into a {@link ColdRoomPersistenceEntity}.
     *
     * @param coldRoom domain aggregate
     * @return persistence entity
     */
    public static ColdRoomPersistenceEntity toPersistenceEntity(ColdRoom coldRoom) {
        var entity = new ColdRoomPersistenceEntity();
        entity.setId(coldRoom.getId());
        entity.setRoomCode(coldRoom.getRoomCode());
        entity.setLocationCode(coldRoom.getLocationCode());
        entity.setAvailableCapacity(StorageCapacityPersistenceEmbeddable.fromDomain(coldRoom.getAvailableCapacity()));
        entity.setActiveBookingId(coldRoom.getActiveBookingId());
        return entity;
    }

    /**
     * Maps a {@link ColdRoomPersistenceEntity} into a {@link ColdRoom} domain aggregate.
     *
     * @param entity persistence entity
     * @return domain aggregate
     */
    public static ColdRoom toDomainEntity(ColdRoomPersistenceEntity entity) {
        return new ColdRoom(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                entity.getAvailableCapacity().toDomain(),
                entity.getActiveBookingId()
        );
    }
}
