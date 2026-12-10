package com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202421065.eb7793u202421065.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link ColdRoomPersistenceEntity}.
 *
 * @author Matthewnhfe
 */
@Repository
public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomPersistenceEntity, Long> {
}
