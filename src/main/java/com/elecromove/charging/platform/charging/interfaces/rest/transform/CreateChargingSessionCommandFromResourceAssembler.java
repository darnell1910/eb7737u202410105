package com.elecromove.charging.platform.charging.interfaces.rest.transform;

import com.elecromove.charging.platform.charging.domain.model.commands.CreateChargingSessionCommand;
import com.elecromove.charging.platform.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;
import com.elecromove.charging.platform.shared.interfaces.rest.transform.EnergyFromResourceAssembler;

public final class CreateChargingSessionCommandFromResourceAssembler {

    private CreateChargingSessionCommandFromResourceAssembler() {
    }

    public static CreateChargingSessionCommand toCommandFromResource(CreateChargingSessionResource resource) {
        return new CreateChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                EnergyFromResourceAssembler.toValueObjectFromResource(resource.requestedEnergy()),
                resource.requestedAt());
    }
}