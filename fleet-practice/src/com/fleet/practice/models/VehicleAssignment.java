package com.fleet.practice.models;

import java.time.LocalDateTime;

public class VehicleAssignment {
    private Long id ;
    private Long employeeId;
    private Long vehicleId ;
    private LocalDateTime assignedAt;
    private LocalDateTime returnedAt ;

    public VehicleAssignment () {}
    public VehicleAssignment (Long id,Long employeeId,Long vehicleId,LocalDateTime assignedAt,LocalDateTime returnedAt){
        this.id = id ;
        this.employeeId = id ;
        this.vehicleId = vehicleId;
        this.assignedAt = assignedAt;
        this.returnedAt = returnedAt;
    }

    public void setId (Long id) {this.id = id;}
    public void setEmployeeId (Long employeeId) {this.employeeId = employeeId;}
    public void setVehicleId(Long vehicleId) {this.vehicleId = vehicleId;}
    public void setAssignedAt (LocalDateTime assignedAt) {this.assignedAt = assignedAt ;}
    public void setReturnedAt (LocalDateTime returnedAt) {this.returnedAt = returnedAt;}

    public Long getId () {return id ;}
    public Long getEmployeeId() {return employeeId;}
    public Long getVehicleId () {return vehicleId;}
    public LocalDateTime getAssignedAt () {return assignedAt;}
    public LocalDateTime getReturnedAt () {return returnedAt;}
}
