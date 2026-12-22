package com.fleet.practice.models;

public class Vehicle {
    private Long id ;
    private String make ;
    private String registration;
    private String model;
    private VehicleStatus vehicleStatus;

    public Vehicle () {}
    public Vehicle (Long id ,String make ,String registration,String model ,VehicleStatus vehicleStatus) {
        this.id = id ;
        this.make = make ;
        this.registration = registration;
        this.model = model;
        this.vehicleStatus = vehicleStatus;
    }

    public void setId(Long id) {
        this.id = id ;
    }
    public void setMake(String make) {
        this.make = make ;
    }
    public void setRegistration (String registration) {
        this.registration = registration;
    }
    public void setModel (String model ) {
        this.model =model ;
    }

    public Long getId(){return id ;}
    public String getMake() {return make ;}
    public String getRegistration() {return registration;}
    public String getModel () {return model ;}
    public VehicleStatus getVehicleStatus () {return vehicleStatus;}
}
