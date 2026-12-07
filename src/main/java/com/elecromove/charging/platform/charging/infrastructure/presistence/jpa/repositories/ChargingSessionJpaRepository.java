package com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.repositories;

import com.elecromove.charging.platform.charging.infrastructure.presistence.jpa.entities.ChargingSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargingSessionJpaRepository extends JpaRepository<ChargingSessionEntity, Long> {
}