package com.elecromove.charging.platform.shared.domain.model.valueobjects;

import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;

import java.util.Arrays;

public enum EnergyUnit {
    KWH,
    /**
     * Watt-hour.
     */
    WH;


    public static EnergyUnit fromValue(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidValueException("energy.unit.required");
        }
        return Arrays.stream(values())
                .filter(unit -> unit.name().equals(value))
                .findFirst()
                .orElseThrow(() -> new InvalidValueException("energy.unit.invalid"));
    }
}