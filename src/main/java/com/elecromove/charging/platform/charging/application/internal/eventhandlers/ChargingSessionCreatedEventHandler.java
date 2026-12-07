package com.elecromove.charging.platform.charging.application.internal.eventhandlers;


import com.elecromove.charging.platform.charging.domain.exceptions.ChargingStationNotFoundException;
import com.elecromove.charging.platform.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class ChargingSessionCreatedEventHandler {

    private final ChargingStationRepository chargingStationRepository;


    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(ChargingSessionCreatedEvent event) {
        var chargingStation = chargingStationRepository.findById(event.stationId())
                .orElseThrow(() -> new ChargingStationNotFoundException(event.stationId()));
        if (chargingStation.hasProcessedSession(event.sessionId())) {
            return;
        }
        chargingStation.reserveEnergy(event.sessionId(), event.requestedEnergy());
        chargingStationRepository.save(chargingStation);
    }
}