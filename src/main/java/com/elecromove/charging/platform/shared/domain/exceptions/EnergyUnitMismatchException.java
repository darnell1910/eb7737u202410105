package com.elecromove.charging.platform.shared.domain.exceptions;

/**
 * Raised when two energy values with different units are combined or compared.
 * No unit conversion is ever performed.
 *
 * @author Darnell Cuba
 */
public class EnergyUnitMismatchException extends BusinessRuleViolationException {

    /**
     * Creates the exception.
     */
    public EnergyUnitMismatchException() {
        super("energy.unit.mismatch");
    }
}