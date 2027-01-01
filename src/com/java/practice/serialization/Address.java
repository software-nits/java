package com.java.practice.serialization;

import java.io.Serializable;

public class Address implements Serializable {
    private String city;
    private String state;
    private String street;
    private Integer pin;

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", street='" + street + '\'' +
                ", pin=" + pin +
                '}';
    }

    public Address(String city, String state, String street, Integer pin) {
        this.city = city;
        this.state = state;
        this.street = street;
        this.pin = pin;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public Integer getPin() {
        return pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
    }
}
