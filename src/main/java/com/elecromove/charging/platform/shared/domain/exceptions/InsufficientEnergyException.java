package com.elecromove.charging.platform.shared.domain.exceptions;


public class InsufficientEnergyException extends BusinessRuleViolationException {

    public InsufficientEnergyException() {
        super("energy.insufficient");
    }
}