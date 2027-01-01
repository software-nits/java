package com.java.practice.altemetix;

public class DeliveryDetails {
    private String deliveryId;
    private String customerId;
    private String deliveryAgent;
    private String city;
    private Integer distanceKm;
    private Integer deliveryTimeHours;
    private String deliveryStatus;
    private Double deliveryCost;
    private Integer customerRating;
    private String vehicleType;

    public DeliveryDetails(String deliveryId, String customerId, String deliveryAgent, String city, Integer distanceKm, Integer deliveryTimeHours, String deliveryStatus, Double deliveryCost, Integer customerRating, String vehicleType) {
        this.deliveryId = deliveryId;
        this.customerId = customerId;
        this.deliveryAgent = deliveryAgent;
        this.city = city;
        this.distanceKm = distanceKm;
        this.deliveryTimeHours = deliveryTimeHours;
        this.deliveryStatus = deliveryStatus;
        this.deliveryCost = deliveryCost;
        this.customerRating = customerRating;
        this.vehicleType = vehicleType;
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(String deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getDeliveryAgent() {
        return deliveryAgent;
    }

    public void setDeliveryAgent(String deliveryAgent) {
        this.deliveryAgent = deliveryAgent;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Integer distanceKm) {
        this.distanceKm = distanceKm;
    }

    public Integer getDeliveryTimeHours() {
        return deliveryTimeHours;
    }

    public void setDeliveryTimeHours(Integer deliveryTimeHours) {
        this.deliveryTimeHours = deliveryTimeHours;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public Double getDeliveryCost() {
        return deliveryCost;
    }

    public void setDeliveryCost(Double deliveryCost) {
        this.deliveryCost = deliveryCost;
    }

    public Integer getCustomerRating() {
        return customerRating;
    }

    public void setCustomerRating(Integer customerRating) {
        this.customerRating = customerRating;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }
}
