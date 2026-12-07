package com.elecromove.charging.platform.charging.application.internal.eventhandlers;


import com.elecromove.charging.platform.charging.domain.model.commands.SeedChargingStationsCommand;
import com.elecromove.charging.platform.charging.domain.services.ChargingStationCommandService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private final ChargingStationCommandService chargingStationCommandService;


    @EventListener
    public void on(ApplicationReadyEvent event) {
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
    }
}