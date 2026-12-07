package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.adapters;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingSession;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingSessionRepository;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.mappers.ChargingSessionPersistenceMapper;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.repositories.ChargingSessionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class ChargingSessionRepositoryAdapter implements ChargingSessionRepository {

    private final ChargingSessionJpaRepository chargingSessionJpaRepository;

    @Override
    public ChargingSession save(ChargingSession chargingSession) {
        var entity = ChargingSessionPersistenceMapper.toEntity(chargingSession);
        return ChargingSessionPersistenceMapper.toDomain(chargingSessionJpaRepository.save(entity));
    }
}