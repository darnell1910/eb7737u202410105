package com.elecromove.charging.platform.shared.domain.model.valueobjects;

import com.elecromove.charging.platform.shared.domain.exceptions.EnergyUnitMismatchException;
import com.elecromove.charging.platform.shared.domain.exceptions.InsufficientEnergyException;
import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;

import java.math.BigDecimal;
import java.util.Objects;

public record Energy(BigDecimal amount, EnergyUnit unit) {

    private static final int MAX_SCALE = 2;

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public Energy {
        if (amount == null) {
            throw new InvalidValueException("energy.amount.required");
        }
        if (unit == null) {
            throw new InvalidValueException("energy.unit.required");
        }
        if (amount.signum() < 0) {
            throw new InvalidValueException("energy.amount.negative");
        }
        if (amount.stripTrailingZeros().scale() > MAX_SCALE) {
            throw new InvalidValueException("energy.amount.scale");
        }
        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new InvalidValueException("energy.amount.out-of-range");
        }
    }


    public boolean isPositive() {
        return amount.signum() > 0;
    }


    public boolean hasSameUnitAs(Energy other) {
        return other != null && unit == other.unit;
    }


    public boolean isGreaterThan(Energy other) {
        ensureSameUnitAs(other);
        return amount.compareTo(other.amount) > 0;
    }


    public Energy subtract(Energy other) {
        ensureSameUnitAs(other);
        var result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new InsufficientEnergyException();
        }
        return new Energy(result, unit);
    }


    private void ensureSameUnitAs(Energy other) {
        if (!hasSameUnitAs(other)) {
            throw new EnergyUnitMismatchException();
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Energy energy)) {
            return false;
        }
        return unit == energy.unit && amount.compareTo(energy.amount) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}