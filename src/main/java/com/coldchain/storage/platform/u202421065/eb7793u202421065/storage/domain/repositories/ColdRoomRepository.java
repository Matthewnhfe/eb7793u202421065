package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.repositories;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

/**
 * Domain repository port for {@link ColdRoom} aggregates.
 *
 * @author Matthewnhfe
 */
public interface ColdRoomRepository {

    /**
     * Retrieves all cold rooms.
     *
     * @return list of cold rooms
     */
    List<ColdRoom> findAll();

    /**
     * Counts all persisted cold rooms.
     *
     * @return cold room count
     */
    long count();

    /**
     * Saves all given cold rooms.
     *
     * @param coldRooms cold rooms to persist
     * @return persisted cold rooms
     */
    List<ColdRoom> saveAll(List<ColdRoom> coldRooms);
}
