package com.elecromove.charging.platform.charging.application.internal.commandservices;

import com.elecromove.charging.platform.charging.domain.exceptions.ChargingStationConcurrencyConflictException;
import com.elecromove.charging.platform.charging.domain.exceptions.ChargingStationNotFoundException;
import com.elecromove.charging.platform.charging.domain.model.aggregates.ChargingSession;
import com.elecromove.charging.platform.charging.domain.model.commands.CreateChargingSessionCommand;
import com.elecromove.charging.platform.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingSessionRepository;
import com.elecromove.charging.platform.charging.domain.repositories.ChargingStationRepository;
import com.elecromove.charging.platform.charging.domain.services.ChargingSessionCommandService;
import com.elecromove.charging.platform.shared.application.result.Result;
import com.elecromove.charging.platform.shared.domain.exceptions.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.time.Clock;

/**
 * Implementation of the {@link ChargingSessionCommandService}.
 * <p>
 * The session registration and the station update run in a single transaction. Any failure, whether it is
 * returned as a {@link Result.Failure} or raised as an exception, rolls back both operations.
 * </p>
 *
 * @author Darnell Cuba
 */
@Service
@RequiredArgsConstructor
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {

    /**
     * Domain repository of charging sessions.
     */
    private final ChargingSessionRepository chargingSessionRepository;

    /**
     * Domain repository of charging stations.
     */
    private final ChargingStationRepository chargingStationRepository;

    /**
     * Publisher of domain events.
     */
    private final ApplicationEventPublisher eventPublisher;

    /**
     * Clock of the business time zone.
     */
    private final Clock clock;

    /**
     * {@inheritDoc}
     * <p>
     * Validation order: invalid data (400), station not found (404), station unavailable (409),
     * different unit (422) and insufficient energy (422). After the session is saved and its identifier is
     * generated, the {@link ChargingSessionCreatedEvent} is published before the transaction is committed.
     * </p>
     */
    @Override
    @Transactional
    public Result<ChargingSession> handle(CreateChargingSessionCommand command) {
        try {
            var chargingSession = new ChargingSession(command, clock);
            var chargingStation = chargingStationRepository.findById(chargingSession.getStationId())
                    .orElseThrow(() -> new ChargingStationNotFoundException(chargingSession.getStationId()));
            chargingStation.ensureCanReserve(chargingSession.getRequestedEnergy());

            var createdChargingSession = chargingSessionRepository.save(chargingSession);
            eventPublisher.publishEvent(new ChargingSessionCreatedEvent(
                    createdChargingSession.getStationId(),
                    createdChargingSession.getId(),
                    createdChargingSession.getRequestedEnergy(),
                    createdChargingSession.getRequestedAt()));
            return Result.success(createdChargingSession);
        } catch (DomainException exception) {
            return rollbackWith(exception);
        } catch (ConcurrencyFailureException exception) {
            return rollbackWith(new ChargingStationConcurrencyConflictException());
        }
    }

    /**
     * Marks the current transaction for rollback and returns the failure.
     *
     * @param error the domain error
     * @return the failed result
     */
    private Result<ChargingSession> rollbackWith(DomainException error) {
        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        return Result.failure(error);
    }
}