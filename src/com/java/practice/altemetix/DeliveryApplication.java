package com.java.practice.altemetix;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class DeliveryApplication {
    static void main() {
        List<DeliveryDetails> deliveryDetailsList = List.of(
                new DeliveryDetails("D001", "C101", "Rahul Sharma", "Mumbai",    12, 1, "Delivered",  150.0, 5, "Bike"),
                new DeliveryDetails("D006", "C106", "Rahul Sharma", "Mumbai",    42, 6, "Delivered",  120.0, 3, "Bike"),
                new DeliveryDetails("D007", "C107", "Rahul Sharma", "Mumbai",    22, 4, "Delivered",  140.0, 4, "Bike"),
                new DeliveryDetails("D002", "C102", "Priya Verma",  "Delhi",     25, 2, "In Transit", 300.0, 4, "Scooter"),
                new DeliveryDetails("D003", "C103", "Amit Patel",   "Bangalore",  8, 1, "Delivered",  100.0, 5, "Bike"),
                new DeliveryDetails("D004", "C104", "Sneha Iyer",   "Chennai",   40, 3, "Pending",    450.0, 3, "Mini Truck"),
                new DeliveryDetails("D005", "C105", "Vikram Singh", "Hyderabad", 18, 2, "Delivered",  220.0, 4, "Scooter")
        );

        deliveryDetailsList.stream().collect(Collectors.groupingBy(DeliveryDetails::getDeliveryAgent)).values().stream()
                .sorted(Comparator.comparing(deliveryDetails -> deliveryDetails.stream()
                        .filter(delivery -> "Delivered".equals(delivery.getDeliveryStatus())).count()* deliveryDetails.stream().mapToInt(DeliveryDetails::getCustomerRating).average().orElse(0.0)))
                .forEach(_ -> {});
        // Identify the top 3 delivery agents based on a score calculated as average rating × number of completed deliveries.
        deliveryDetailsList.stream().collect(Collectors.groupingBy(DeliveryDetails::getDeliveryAgent))//.entrySet().stream().sorted((entry1, entry2) -> entry1.getKey().compareTo(entry2.getKey())).limit(3)
                .forEach((deliveryAgent, deliveries) ->
                        System.out.printf("%s: %f %n", deliveryAgent, deliveries.stream().filter(delivery -> "Delivered".equals(delivery.getDeliveryStatus())).count()*
                                deliveries.stream().mapToInt(DeliveryDetails::getCustomerRating).average().orElse(0.0)));

        List<DeliveryDetails> completedDeliveries = deliveryDetailsList.stream().filter(delivery -> "Delivered".equals(delivery.getDeliveryStatus())).toList();

        // Group completed deliveries by delivery agent and calculate total distance and average customer rating
        deliveryDetailsList.stream().collect(Collectors.groupingBy(DeliveryDetails::getDeliveryAgent))
                .forEach((deliveryAgent, deliveries) ->
                        System.out.printf("%s: %d %.2f%n", deliveryAgent, deliveries.stream().mapToInt(DeliveryDetails::getDistanceKm).sum(),
                                deliveries.stream().mapToInt(DeliveryDetails::getCustomerRating).average().orElse(0.0)));

        // Calculate the overall average cost per kilometer for completed deliveries
        double averageCostPerKm = completedDeliveries.stream()
                .mapToDouble(delivery -> delivery.getDeliveryCost() / delivery.getDistanceKm())
                .average()
                .orElse(0.0);

        System.out.printf("Overall average cost per kilometer: %.2f%n", averageCostPerKm);
        System.out.println("Completed deliveries:");

        completedDeliveries.stream().filter(delivery -> delivery.getDeliveryCost() / delivery.getDistanceKm() > averageCostPerKm).toList().forEach(delivery -> System.out.printf("%s: %.2f (above average)%n", delivery.getDeliveryId(), delivery.getDeliveryCost() / delivery.getDistanceKm()));
        completedDeliveries.forEach(delivery -> {
                    double costPerKm = delivery.getDeliveryCost() / delivery.getDistanceKm();
                    System.out.printf("%s: %.2f%s%n", delivery.getDeliveryId(), costPerKm, costPerKm > averageCostPerKm ? " (above average)" : "");
                });
    }
}