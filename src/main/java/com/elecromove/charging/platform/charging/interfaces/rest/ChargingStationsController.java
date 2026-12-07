package com.elecromove.charging.platform.charging.interfaces.rest;

import com.elecromove.charging.platform.charging.domain.model.queries.GetAllChargingStationsQuery;
import com.elecromove.charging.platform.charging.domain.services.ChargingStationQueryService;
import com.elecromove.charging.platform.charging.interfaces.rest.resources.ChargingStationResource;
import com.elecromove.charging.platform.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/charging-stations", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChargingStationsController {

    private final ChargingStationQueryService chargingStationQueryService;

    @GetMapping
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var chargingStations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var resources = chargingStations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}