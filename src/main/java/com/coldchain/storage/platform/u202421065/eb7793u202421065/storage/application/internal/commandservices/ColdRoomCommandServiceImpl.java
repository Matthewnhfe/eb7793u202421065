package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.shared.domain.model.valueobjects.StorageCapacityUnit;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.commands.SeedColdRoomsCommand;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.application.commandservices.ColdRoomCommandService;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.repositories.ColdRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Implementation of {@link ColdRoomCommandService}.
 *
 * @author Matthewnhfe
 */
@Service
public class ColdRoomCommandServiceImpl implements ColdRoomCommandService {

    private final ColdRoomRepository coldRoomRepository;

    /**
     * Creates a new {@link ColdRoomCommandServiceImpl}.
     *
     * @param coldRoomRepository domain repository for cold rooms
     */
    public ColdRoomCommandServiceImpl(ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    /**
     * Seeds the initial cold rooms when the cold rooms table is empty.
     *
     * @param command seeding command
     */
    @Override
    @Transactional
    public void handle(SeedColdRoomsCommand command) {
        if (coldRoomRepository.count() > 0) {
            return;
        }
        var initialColdRooms = List.of(
                new ColdRoom("CC-420001", "LIM01", new StorageCapacity(new BigDecimal("12000"), StorageCapacityUnit.KG)),
                new ColdRoom("CC-420002", "LIM02", new StorageCapacity(new BigDecimal("85.5"), StorageCapacityUnit.TON)),
                new ColdRoom("CC-420003", "LIM03", new StorageCapacity(new BigDecimal("0"), StorageCapacityUnit.KG)),
                new ColdRoom("CC-420004", "LIM04", new StorageCapacity(new BigDecimal("6450.75"), StorageCapacityUnit.KG))
        );
        coldRoomRepository.saveAll(initialColdRooms);
    }
}
