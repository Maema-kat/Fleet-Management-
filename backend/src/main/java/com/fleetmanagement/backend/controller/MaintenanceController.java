package com.fleetmanagement.backend.controller;

import com.fleetmanagement.backend.dto.MaintenanceRequest;
import com.fleetmanagement.backend.dto.MaintenanceResponse;
import com.fleetmanagement.backend.service.MaintenanceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponse createMaintenance(@RequestBody MaintenanceRequest request) {
        return maintenanceService.createMaintenance(request);
    }

    @GetMapping
    public List<MaintenanceResponse> getAllMaintenance() {
        return maintenanceService.getAllMaintenance();
    }

    @GetMapping("/{id}")
    public MaintenanceResponse getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    @PatchMapping("/{id}/start")
    public MaintenanceResponse startMaintenance(@PathVariable Long id) {
        return maintenanceService.startMaintenance(id);
    }

    @PatchMapping("/{id}/complete")
    public MaintenanceResponse completeMaintenance(@PathVariable Long id) {
        return maintenanceService.completeMaintenance(id);
    }
}
