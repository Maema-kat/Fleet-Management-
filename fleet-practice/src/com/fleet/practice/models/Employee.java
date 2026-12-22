package com.fleet.practice.models;

public class Employee {


    private Long id ;
    private String fullName ;
    private String department ;
    private boolean suspended ;

    public Employee() {}

    public Employee (Long id ,String fullName ,String department,boolean suspended ) {
        this.id = id ;
        this.fullName =fullName;
        this .department = department;
        this. suspended = suspended;
    }
    public void setId(Long id) {
        this.id = id ;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public void setDepartment(String department) {
        this.department = department;    }

    public void setSuspended(boolean suspended ) {
        this.suspended = suspended;
    }

    public Long getId() {return id ;}
    public String getFullName() {return fullName;}
    public String getDepartment() {return department;}
    public Boolean getSuspended () {return suspended;}
}
