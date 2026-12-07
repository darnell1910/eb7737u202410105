package com.elecromove.charging.platform.charging.application.internal.commandservices;



import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingStation;
import com.elecromove.charging.platform.charging.domain.model.commands.SeedChargingStationsCommand;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.StationCode;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingStationRepository;
import com.elecromove.charging.platform.charging.domain.services.ChargingStationCommandService;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.EnergyUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChargingStationCommandServiceImpl implements ChargingStationCommandService {


    private final ChargingStationRepository chargingStationRepository;


    @Override
    @Transactional
    public void handle(SeedChargingStationsCommand command) {
        if (!chargingStationRepository.isEmpty()) {
            return;
        }
        initialChargingStations().forEach(chargingStationRepository::save);
    }

    private List<ChargingStation> initialChargingStations() {
        return List.of(
                createChargingStation("EM-200001", "LIM01", "80", EnergyUnit.KWH),
                createChargingStation("EM-200002", "LIM02", "120000", EnergyUnit.WH),
                createChargingStation("EM-200003", "LIM03", "0", EnergyUnit.KWH),
                createChargingStation("EM-200004", "LIM04", "65.5", EnergyUnit.KWH));
    }

    private ChargingStation createChargingStation(String stationCode, String locationCode,
                                                  String amount, EnergyUnit unit) {
        return new ChargingStation(new StationCode(stationCode), locationCode, new Energy(new BigDecimal(amount), unit));
    }
}