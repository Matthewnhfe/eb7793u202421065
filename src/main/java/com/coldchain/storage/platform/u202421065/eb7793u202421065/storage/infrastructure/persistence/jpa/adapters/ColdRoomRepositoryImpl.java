package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * JPA repository adapter implementing {@link ColdRoomRepository}.
 *
 * @author Matthewnhfe
 */
@Component
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository persistenceRepository;

    /**
     * Creates a new {@link ColdRoomRepositoryImpl}.
     *
     * @param persistenceRepository Spring Data JPA repository for cold room entities
     */
    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<ColdRoom> findAll() {
        return persistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainEntity)
                .toList();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public long count() {
        return persistenceRepository.count();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<ColdRoom> saveAll(List<ColdRoom> coldRooms) {
        var entities = coldRooms.stream()
                .map(ColdRoomPersistenceAssembler::toPersistenceEntity)
                .toList();
        return persistenceRepository.saveAll(entities).stream()
                .map(ColdRoomPersistenceAssembler::toDomainEntity)
                .toList();
    }
}
