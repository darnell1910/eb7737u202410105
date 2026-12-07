package com.elecromove.charging.platform.charging.interfaces.rest;

import com.elecromove.charging.platform.charging.domain.services.ChargingSessionCommandService;
import com.elecromove.charging.platform.charging.interfaces.rest.resources.ChargingSessionResource;
import com.elecromove.charging.platform.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.elecromove.charging.platform.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.elecromove.charging.platform.charging.interfaces.rest.transform.CreateChargingSessionCommandFromResourceAssembler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1/charging-sessions", produces = MediaType.APPLICATION_JSON_VALUE)
public class ChargingSessionsController {

    private final ChargingSessionCommandService chargingSessionCommandService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ChargingSessionResource> createChargingSession(@RequestBody CreateChargingSessionResource resource) {
        var command = CreateChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var chargingSession = chargingSessionCommandService.handle(command).getOrThrow();
        var chargingSessionResource = ChargingSessionResourceFromEntityAssembler.toResourceFromEntity(chargingSession);
        return new ResponseEntity<>(chargingSessionResource, HttpStatus.CREATED);
    }
}