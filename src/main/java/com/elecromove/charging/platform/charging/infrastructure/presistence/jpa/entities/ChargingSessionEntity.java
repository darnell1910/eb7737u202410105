package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.entities;

import com.elecromove.charging.platform.charging.domain.model.valueobjects.SessionStatus;
import com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.entities.AuditablePersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@Entity(name = "ChargingSession")
public class ChargingSessionEntity extends AuditablePersistenceEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private Long stationId;


    @Column(nullable = false, length = 6)
    private String vehiclePlate;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount",
                    column = @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit",
                    column = @Column(name = "requested_energy_unit", nullable = false, length = 3))
    })
    private EnergyEmbeddable requestedEnergy;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private SessionStatus sessionStatus;


    @Column(nullable = false)
    private LocalDateTime requestedAt;
}