package com.elecromove.charging.platform.charging.interfaces.rest.resources;

import com.elecromove.charging.platform.shared.interfaces.rest.resources.EnergyResource;
import com.fasterxml.jackson.annotation.JsonInclude;

public record ChargingStationResource(Long id, String stationCode, String locationCode, EnergyResource availableEnergy, @JsonInclude(JsonInclude.Include.ALWAYS) Long activeSessionId, String stationStatus) {
}