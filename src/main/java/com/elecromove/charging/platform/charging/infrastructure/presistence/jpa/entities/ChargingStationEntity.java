package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.entities;

import com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.elecromove.charging.platform.shared.infraestructure.persistence.jpa.entities.AuditablePersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity(name = "ChargingStation")
public class ChargingStationEntity extends AuditablePersistenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount",
                    column = @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit",
                    column = @Column(name = "available_energy_unit", nullable = false, length = 3))
    })
    private EnergyEmbeddable availableEnergy;

    private Long activeSessionId;

    @Version
    private Long version;
}