package com.java.practice.serialization;

import java.io.Serializable;

public class Company implements Serializable {
    private String name;
    private Integer id;
    private String address;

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
        return "Company{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", address='" + address + '\'' +
                '}';
    }

    public Company(String name, Integer id, String address) {
        this.name = name;
        this.id = id;
        this.address = address;
    }
}
