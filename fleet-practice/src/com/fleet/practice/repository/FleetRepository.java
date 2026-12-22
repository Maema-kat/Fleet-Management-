package com.fleet.practice.repository;
import com.fleet.practice.models.Employee;
import com.fleet.practice.models.Vehicle;
import com.fleet.practice.models.VehicleAssignment;




import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FleetRepository {
    private final List<Employee> employees = new ArrayList<>();
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<VehicleAssignment> assignments = new ArrayList<>();

    // --- Add operations ---

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        employees.add(employee);
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }
        vehicles.add(vehicle);
    }

    public void addAssignment(VehicleAssignment assignment) {
        if (assignment == null) {
            throw new IllegalArgumentException("Assignment cannot be null");
        }
        assignments.add(assignment);
    }

    // --- Find & retrieve operations ---

    public Optional<Employee> findEmployeeById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        for (Employee employee : employees) {
            if (id.equals(employee.getId())) {
                return Optional.of(employee);
            }
        }
        return Optional.empty();
    }

    public Optional<Vehicle> findVehicleByRegistration(String registration) {
        if (registration == null) {
            return Optional.empty();
        }
        for (Vehicle vehicle : vehicles) {
            if (registration.equalsIgnoreCase(vehicle.getRegistration())) {
                return Optional.of(vehicle);
            }
        }
        return Optional.empty();
    }

    public Optional<VehicleAssignment> findAssignmentById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        for (VehicleAssignment assignment : assignments) {
            if (id.equals(assignment.getId())) {
                return Optional.of(assignment);
            }
        }
        return Optional.empty();
    }

    public List<VehicleAssignment> findAllAssignments() {
        return new ArrayList<>(assignments);
    }
}