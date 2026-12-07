package com.elecromove.charging.platform.charging.domain.services;
import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingSession;
import com.elecromove.charging.platform.charging.domain.model.commands.CreateChargingSessionCommand;
import com.elecromove.charging.platform.shared.application.result.Result;


public interface ChargingSessionCommandService {
    Result<ChargingSession> handle(CreateChargingSessionCommand command);
}