package com.elecromove.charging.platform.charging.domain.model.aggregates;


import com.elecromove.charging.platform.charging.domain.exceptions.ChargingStationUnavailableException;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.StationCode;
import com.elecromove.charging.platform.charging.domain.model.valueobjects.StationStatus;
import com.elecromove.charging.platform.shared.domain.exceptions.EnergyUnitMismatchException;
import com.elecromove.charging.platform.shared.domain.exceptions.InsufficientEnergyException;
import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;
import com.elecromove.charging.platform.shared.domain.model.valueobjects.Energy;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ChargingStation {

    private Long id;

    private StationCode stationCode;


    private String locationCode;


    private Energy availableEnergy;


    private Long activeSessionId;


    private Long version;

    public ChargingStation(StationCode stationCode, String locationCode, Energy availableEnergy) {
        if (stationCode == null) {
            throw new InvalidValueException("charging-station.station-code.required");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new InvalidValueException("charging-station.location-code.required");
        }
        if (availableEnergy == null) {
            throw new InvalidValueException("charging-station.available-energy.required");
        }
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = null;
    }

    public StationStatus getStationStatus() {
        return availableEnergy.isPositive() && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }


    public boolean hasProcessedSession(Long sessionId) {
        return sessionId != null && sessionId.equals(activeSessionId);
    }

    public void ensureCanReserve(Energy requestedEnergy) {
        if (!isEligibleForCharging()) {
            throw new ChargingStationUnavailableException();
        }
        if (!availableEnergy.hasSameUnitAs(requestedEnergy)) {
            throw new EnergyUnitMismatchException();
        }
        if (requestedEnergy.isGreaterThan(availableEnergy)) {
            throw new InsufficientEnergyException();
        }
    }

    public void reserveEnergy(Long sessionId, Energy requestedEnergy) {
        if (sessionId == null) {
            throw new InvalidValueException("charging-station.active-session-id.required");
        }
        ensureCanReserve(requestedEnergy);
        this.availableEnergy = availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }
}