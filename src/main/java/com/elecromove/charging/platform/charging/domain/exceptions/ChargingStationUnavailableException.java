package com.elecromove.charging.platform.charging.domain.exceptions;


import com.elecromove.charging.platform.shared.domain.exceptions.ResourceConflictException;


public class ChargingStationUnavailableException extends ResourceConflictException {

    public ChargingStationUnavailableException() {
        super("charging-station.unavailable");
    }
}