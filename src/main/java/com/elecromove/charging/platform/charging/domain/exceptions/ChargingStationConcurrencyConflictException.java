package com.elecromove.charging.platform.charging.domain.exceptions;

import com.elecromove.charging.platform.shared.domain.exceptions.ResourceConflictException;


public class ChargingStationConcurrencyConflictException extends ResourceConflictException {


    public ChargingStationConcurrencyConflictException() {
        super("charging-station.concurrency-conflict");
    }
}