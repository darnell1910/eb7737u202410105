package com.elecromove.charging.platform.charging.domain.model.valueobjects;

import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;

import java.util.regex.Pattern;

public record StationCode(String value) {

    private static final Pattern FORMAT = Pattern.compile("^EM-\\d{6}$");

    public StationCode {
        if (value == null || value.isBlank()) {
            throw new InvalidValueException("charging-station.station-code.required");
        }
        if (!FORMAT.matcher(value).matches()) {
            throw new InvalidValueException("charging-station.station-code.invalid");
        }
    }
}