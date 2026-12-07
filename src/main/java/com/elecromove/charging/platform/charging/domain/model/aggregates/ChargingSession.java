package com.elecromove.charging.platform.charging.domain.model.aggregates;

import com.elecromove.charging.platform.charging.domain.model.commands.CreateChargingSessionCommand;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.SessionStatus;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.VehiclePlate;
import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Clock;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ChargingSession {

    private Long id;


    private Long stationId;


    private VehiclePlate vehiclePlate;


    private Energy requestedEnergy;


    private SessionStatus sessionStatus;

    private LocalDateTime requestedAt;


    public ChargingSession(CreateChargingSessionCommand command, Clock clock) {
        this.stationId = requireValidStationId(command.stationId());
        this.vehiclePlate = new VehiclePlate(command.vehiclePlate());
        this.requestedEnergy = requirePositiveEnergy(command.requestedEnergy());
        this.requestedAt = requireNotFutureDateTime(command.requestedAt(), clock);
        this.sessionStatus = SessionStatus.PENDING;
    }


    private static Long requireValidStationId(Long stationId) {
        if (stationId == null) {
            throw new InvalidValueException("charging-session.station-id.required");
        }
        if (stationId <= 0) {
            throw new InvalidValueException("charging-session.station-id.positive");
        }
        return stationId;
    }


    private static Energy requirePositiveEnergy(Energy requestedEnergy) {
        if (requestedEnergy == null) {
            throw new InvalidValueException("charging-session.requested-energy.required");
        }
        if (!requestedEnergy.isPositive()) {
            throw new InvalidValueException("charging-session.requested-energy.positive");
        }
        return requestedEnergy;
    }


    private static LocalDateTime requireNotFutureDateTime(LocalDateTime requestedAt, Clock clock) {
        if (requestedAt == null) {
            throw new InvalidValueException("charging-session.requested-at.required");
        }
        if (requestedAt.isAfter(LocalDateTime.now(clock))) {
            throw new InvalidValueException("charging-session.requested-at.future");
        }
        return requestedAt;
    }
}