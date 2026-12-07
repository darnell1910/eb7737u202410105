package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.mappers;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingSession;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.VehiclePlate;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.entities.ChargingSessionEntity;
import com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.embeddables.EnergyEmbeddable;

public final class ChargingSessionPersistenceMapper {


    private ChargingSessionPersistenceMapper() {
    }

    public static ChargingSession toDomain(ChargingSessionEntity entity) {
        return new ChargingSession(
                entity.getId(),
                entity.getStationId(),
                new VehiclePlate(entity.getVehiclePlate()),
                entity.getRequestedEnergy().toDomain(),
                entity.getSessionStatus(),
                entity.getRequestedAt());
    }


    public static ChargingSessionEntity toEntity(ChargingSession chargingSession) {
        var entity = new ChargingSessionEntity();
        entity.setId(chargingSession.getId());
        entity.setStationId(chargingSession.getStationId());
        entity.setVehiclePlate(chargingSession.getVehiclePlate().value());
        entity.setRequestedEnergy(EnergyEmbeddable.fromDomain(chargingSession.getRequestedEnergy()));
        entity.setSessionStatus(chargingSession.getSessionStatus());
        entity.setRequestedAt(chargingSession.getRequestedAt());
        return entity;
    }
}