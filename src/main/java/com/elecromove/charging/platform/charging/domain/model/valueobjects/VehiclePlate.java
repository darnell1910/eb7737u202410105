package com.elecromove.charging.platform.charging.domain.model.valueobjects;

import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;

import java.util.regex.Pattern;


public record VehiclePlate(String value) {

    private static final Pattern FORMAT = Pattern.compile("^[A-Z]{3}\\d{3}$");

    public VehiclePlate {
        if (value == null || value.isBlank()) {
            throw new InvalidValueException("charging-session.vehicle-plate.required");
        }
        if (!FORMAT.matcher(value).matches()) {
            throw new InvalidValueException("charging-session.vehicle-plate.invalid");
        }
    }
}