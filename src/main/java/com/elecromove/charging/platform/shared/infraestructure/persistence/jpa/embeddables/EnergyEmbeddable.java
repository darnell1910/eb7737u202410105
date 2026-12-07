package com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.embeddables;

import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.math.BigDecimal;

public record EnergyEmbeddable(
        @Column(nullable = false, precision = 15, scale = 2) BigDecimal amount,
        @Enumerated(EnumType.STRING) @Column(nullable = false, length = 3) EnergyUnit unit) {

    public static EnergyEmbeddable fromDomain(Energy energy) {
        return new EnergyEmbeddable(energy.amount(), energy.unit());
    }

    public Energy toDomain() {
        return new Energy(amount, unit);
    }
}