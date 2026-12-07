package com.elecromove.charging.platform.charging.interfaces.rest.resources;

import com.elecromove.charging.platform.shared.interfaces.rest.resources.EnergyResource;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ChargingSessionResource(Long id, Long stationId, String vehiclePlate, EnergyResource requestedEnergy, @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt, String sessionStatus) {
}