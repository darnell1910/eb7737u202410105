package com.elecromove.charging.platform.charging.domain.services;

import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;
import com.elecromove.charging.platform.charging.domain.model.queries.GetAllChargingStationsQuery;

import java.util.List;

public interface ChargingStationQueryService {

    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}