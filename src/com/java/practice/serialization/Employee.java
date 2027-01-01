package com.java.practice.serialization;

import java.io.Serializable;

public class Employee extends Address implements Serializable {
    private String name;
    private Integer id;
    private String employeeAddress;
    private Company company;

    public void setCompany(Company company) {
        this.company = company;
    }

    public Company getCompany() {
        return company;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", employeeAddress='" + employeeAddress + '\'' +
                ", company=" + company +
                '}';
    }

    public Employee(String name, Integer id, String address, Company company) {
        super("Hyd","Telangana", "hi-tech-city", 500050);
        this.name = name;
        this.id = id;
        this.employeeAddress = address;
        this.company = company;
    }
}
