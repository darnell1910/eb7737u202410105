package com.elecromove.charging.platform.charging.domain.repositories;
import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

public interface ChargingStationRepository {

    Optional<ChargingStation> findById(Long id);
    List<ChargingStation> findAll();
    ChargingStation save(ChargingStation chargingStation);

    boolean isEmpty();
}