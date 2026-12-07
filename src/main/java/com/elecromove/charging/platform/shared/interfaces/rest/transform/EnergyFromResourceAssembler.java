package com.elecromove.charging.platform.shared.interfaces.rest.transform;

import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.EnergyUnit;
import com.elecromove.charging.platform.shared.interfaces.rest.resources.EnergyResource;


public final class EnergyFromResourceAssembler {


    private EnergyFromResourceAssembler() {
    }

    public static Energy toValueObjectFromResource(EnergyResource resource) {
        if (resource == null) {
            return null;
        }
        return new Energy(resource.amount(), EnergyUnit.fromValue(resource.unit()));
    }
}