package com.java.practice;

import java.util.Arrays;
import java.util.List;

public class Employee {
    private String name;
    private Integer id;
    private String address;

    public static List<Employee> getEmployees() {
        List<Employee> employees = Arrays.asList(
                new Employee("Rajnish", 101, "Hyd"),
                new Employee("rajnish", 105, "Hyd"),
                new Employee("manish", 105, "kolkata"),
                new Employee("manish", 108, "kolkata"),
                new Employee("mohit", 104, "andhra"),
                new Employee("mohit", 102, "andhra"),
                new Employee("mohit", 109, "andhra"),
                new Employee("rajnish", 105, "bihar"),
                new Employee("ravi", 103, "patna"));
        return employees;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", address='" + address + '\'' +
                '}';
    }

    public Employee(String name, Integer id, String address) {
        this.name = name;
        this.id = id;
        this.address = address;
    }
}
