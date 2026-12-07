package com.elecromove.charging.platform.charging.application.internal.queryservices;


import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;
import com.elecromove.charging.platform.charging.domain.model.queries.GetAllChargingStationsQuery;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingStationRepository;
import com.elecromove.charging.platform.charging.domain.services.ChargingStationQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {


    private final ChargingStationRepository chargingStationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}