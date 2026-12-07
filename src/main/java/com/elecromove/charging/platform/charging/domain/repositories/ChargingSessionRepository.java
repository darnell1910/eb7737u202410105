package com.elecromove.charging.platform.charging.domain.repositories;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingSession;

public interface ChargingSessionRepository {
    ChargingSession save(ChargingSession chargingSession);
}