package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.internal.queryservices;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of {@link ColdRoomQueryService}.
 *
 * @author Matthewnhfe
 */
@Service
public class ColdRoomQueryServiceImpl implements ColdRoomQueryService {

    private final ColdRoomRepository coldRoomRepository;

    /**
     * Creates a new {@link ColdRoomQueryServiceImpl}.
     *
     * @param coldRoomRepository domain repository for cold rooms
     */
    public ColdRoomQueryServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    /**
     * Retrieves all cold rooms from the domain repository.
     *
     * @param query query object
     * @return list of {@link ColdRoom}
     */
    @Override
    @Transactional(readOnly = true)
    public List<ColdRoom> handle(GetAllColdRoomsQuery query) {
        return coldRoomRepository.findAll();
    }
}
