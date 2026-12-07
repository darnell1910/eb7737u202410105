package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.mappers;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.StationCode;
import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.entities.ChargingStationEntity;
import com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.embeddables.EnergyEmbeddable;


public final class ChargingStationPersistenceMapper {

    private ChargingStationPersistenceMapper() {
    }


    public static ChargingStation toDomain(ChargingStationEntity entity) {
        return new ChargingStation(
                entity.getId(),
                new StationCode(entity.getStationCode()),
                entity.getLocationCode(),
                entity.getAvailableEnergy().toDomain(),
                entity.getActiveSessionId(),
                entity.getVersion());
    }


    public static ChargingStationEntity toNewEntity(ChargingStation chargingStation) {
        var entity = new ChargingStationEntity();
        entity.setStationCode(chargingStation.getStationCode().value());
        entity.setLocationCode(chargingStation.getLocationCode());
        applyChanges(chargingStation, entity);
        return entity;
    }

    public static void applyChanges(ChargingStation chargingStation, ChargingStationEntity entity) {
        entity.setAvailableEnergy(EnergyEmbeddable.fromDomain(chargingStation.getAvailableEnergy()));
        entity.setActiveSessionId(chargingStation.getActiveSessionId());
    }
}