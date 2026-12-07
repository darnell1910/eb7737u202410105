package com.elecromove.charging.platform.shared.interfaces.rest.resources;
import java.math.BigDecimal;

public record EnergyResource(BigDecimal amount, String unit) {
}