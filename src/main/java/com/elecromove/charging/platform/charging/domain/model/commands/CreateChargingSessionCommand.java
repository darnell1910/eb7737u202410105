package com.elecromove.charging.platform.charging.domain.model.commands;

import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

public record CreateChargingSessionCommand(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {
}