package com.fleetmanagement.backend.repository;

import com.fleetmanagement.backend.entity.Maintenance;
import com.fleetmanagement.backend.enums.MaintenanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
    boolean existsByVehicle_IdAndStatus(Long vehicleId, MaintenanceStatus status);
}
