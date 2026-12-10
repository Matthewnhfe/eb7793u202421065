package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.queryservices;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;

import java.util.List;

/**
 * Application query service for cold rooms.
 *
 * @author Matthewnhfe
 */
public interface ColdRoomQueryService {

    /**
     * Retrieves all cold rooms.
     *
     * @param query query object
     * @return list of {@link ColdRoom}
     */
    List<ColdRoom> handle(GetAllColdRoomsQuery query);
}
