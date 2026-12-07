package com.elecromove.charging.platform.charging.domain.services;

import com.elecromove.charging.platform.charging.domain.model.commands.SeedChargingStationsCommand;


public interface ChargingStationCommandService {
    void handle(SeedChargingStationsCommand command);
}