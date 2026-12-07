package com.elecromove.charging.platform.charging.interfaces.rest.transform;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingSession;
import com.elecromove.charging.platform.charging.interfaces.rest.resources.ChargingSessionResource;
import com.elecromove.charging.platform.shared.interfaces.rest.transform.EnergyResourceFromValueObjectsAssembler;

public final class ChargingSessionResourceFromEntityAssembler {

    private ChargingSessionResourceFromEntityAssembler() {
    }

    public static ChargingSessionResource toResourceFromEntity(ChargingSession entity) {
        return new ChargingSessionResource(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate().value(),
                EnergyResourceFromValueObjectsAssembler.toResourceFromValueObject(entity.getRequestedEnergy()),
                entity.getRequestedAt(),
                entity.getSessionStatus().name());
    }
}