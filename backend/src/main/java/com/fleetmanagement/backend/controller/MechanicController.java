package com.fleetmanagement.backend.controller;
import com.fleetmanagement.backend.entity.Mechanic;
import com.fleetmanagement.backend.service.MechanicService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/mechanics")
public class MechanicController {

    private final MechanicService mechanicService;

    public MechanicController(MechanicService mechanicService) {
        this.mechanicService = mechanicService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mechanic createMechanic(@Valid @RequestBody Mechanic mechanic) {
        return mechanicService.createMechanic(mechanic);
    }

    @GetMapping("/{id}")
    public Mechanic getMechanic(@PathVariable Long id) {
        return mechanicService.getMechanicById(id);
    }

    @GetMapping
    public List<Mechanic> getAllMechanics() {
        return mechanicService.getAllMechanics();
    }

    @PutMapping("/{id}")
    public Mechanic updateMechanic(@PathVariable Long id, @Valid @RequestBody Mechanic mechanic) {
        return mechanicService.updateMechanic(id, mechanic);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMechanic(@PathVariable Long id) {
        mechanicService.deleteMechanic(id);
    }
}
