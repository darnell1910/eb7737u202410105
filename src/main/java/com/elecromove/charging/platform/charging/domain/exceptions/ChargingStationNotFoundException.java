package com.elecromove.charging.platform.charging.domain.exceptions;

import com.elecromove.charging.platform.shared.domain.exceptions.ResourceNotFoundException;


public class ChargingStationNotFoundException extends ResourceNotFoundException {

    public ChargingStationNotFoundException(Long stationId) {
        super("charging-station.not-found", stationId);
    }
}