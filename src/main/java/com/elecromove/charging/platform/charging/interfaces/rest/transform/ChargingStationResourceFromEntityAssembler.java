package com.elecromove.charging.platform.charging.interfaces.rest.transform;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;
import com.elecromove.charging.platform.charging.interfaces.rest.resources.ChargingStationResource;
import com.elecromove.charging.platform.shared.interfaces.rest.transform.EnergyResourceFromValueObjectsAssembler;

public final class ChargingStationResourceFromEntityAssembler {

    private ChargingStationResourceFromEntityAssembler() {
    }

    public static ChargingStationResource toResourceFromEntity(ChargingStation entity) {
        return new ChargingStationResource(
                entity.getId(),
                entity.getStationCode().value(),
                entity.getLocationCode(),
                EnergyResourceFromValueObjectsAssembler.toResourceFromValueObject(entity.getAvailableEnergy()),
                entity.getActiveSessionId(),
                entity.getStationStatus().name());
    }
}