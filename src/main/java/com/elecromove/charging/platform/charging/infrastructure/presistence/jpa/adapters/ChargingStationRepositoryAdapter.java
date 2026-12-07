package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.adapters;

import com.elecromove.charging.platform.charging.domain.exceptions.ChargingStationNotFoundException;
import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingStationRepository;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.entities.ChargingStationEntity;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.mappers.ChargingStationPersistenceMapper;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.repositories.ChargingStationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Component
@RequiredArgsConstructor
public class ChargingStationRepositoryAdapter implements ChargingStationRepository {


    private final ChargingStationJpaRepository chargingStationJpaRepository;


    @Override
    public Optional<ChargingStation> findById(Long id) {
        return chargingStationJpaRepository.findById(id).map(ChargingStationPersistenceMapper::toDomain);
    }

    @Override
    public List<ChargingStation> findAll() {
        return chargingStationJpaRepository.findAll().stream()
                .map(ChargingStationPersistenceMapper::toDomain)
                .toList();
    }


    @Override
    public ChargingStation save(ChargingStation chargingStation) {
        if (chargingStation.getId() == null) {
            var newEntity = ChargingStationPersistenceMapper.toNewEntity(chargingStation);
            return ChargingStationPersistenceMapper.toDomain(chargingStationJpaRepository.save(newEntity));
        }
        var entity = chargingStationJpaRepository.findById(chargingStation.getId())
                .orElseThrow(() -> new ChargingStationNotFoundException(chargingStation.getId()));
        if (!Objects.equals(entity.getVersion(), chargingStation.getVersion())) {
            throw new ObjectOptimisticLockingFailureException(ChargingStationEntity.class, chargingStation.getId());
        }
        ChargingStationPersistenceMapper.applyChanges(chargingStation, entity);
        return ChargingStationPersistenceMapper.toDomain(chargingStationJpaRepository.saveAndFlush(entity));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isEmpty() {
        return chargingStationJpaRepository.count() == 0;
    }
}