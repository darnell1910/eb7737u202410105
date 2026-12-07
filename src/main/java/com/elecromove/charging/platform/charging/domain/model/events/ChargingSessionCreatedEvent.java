package com.elecromove.charging.platform.charging.domain.model.events;

import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

public record ChargingSessionCreatedEvent(Long stationId, Long sessionId, Energy requestedEnergy, LocalDateTime requestedAt) {
}