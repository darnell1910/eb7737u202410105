package com.elecromove.charging.platform.shared.interfaces.rest.transform;

import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;
import com.elecromove.charging.platform.shared.interfaces.rest.resources.EnergyResource;


public final class EnergyResourceFromValueObjectsAssembler {


    private EnergyResourceFromValueObjectsAssembler() {
    }

    public static EnergyResource toResourceFromValueObject(Energy energy) {
        var amount = energy.amount().stripTrailingZeros();
        if (amount.scale() < 0) {
            amount = amount.setScale(0);
        }
        return new EnergyResource(amount, energy.unit().name());
    }
}
