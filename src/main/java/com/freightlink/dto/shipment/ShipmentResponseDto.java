package com.freightlink.dto.shipment;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


public class ShipmentResponseDto {
    private String shipmentId;
    private String currentLocation;
    private String shipmentStatus;
    private List<String> routePath;
    private double totalDistance;
    private LocalDateTime date;
    private LocalDate estimatedDate;
    private double price;

    private String carrierName;
    private String carrierId;

    private String origin;
    private String destination;
    private String mode;
    private Double weight;
    private LocalDate bookingDate;


    public ShipmentResponseDto() {
    }

    public ShipmentResponseDto(String shipmentId, String currentLocation, String shipmentStatus, List<String> routePath, double totalDistance, LocalDateTime date, LocalDate estimatedDate, double price, String carrierName, String carrierId, String origin, String destination, String mode, Double weight, LocalDate bookingDate) {
        this.shipmentId = shipmentId;
        this.currentLocation = currentLocation;
        this.shipmentStatus = shipmentStatus;
        this.routePath = routePath;
        this.totalDistance = totalDistance;
        this.date = date;
        this.estimatedDate = estimatedDate;
        this.price = price;
        this.carrierName = carrierName;
        this.carrierId = carrierId;
        this.origin = origin;
        this.destination = destination;
        this.mode = mode;
        this.weight = weight;
        this.bookingDate = bookingDate;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getShipmentStatus() {
        return shipmentStatus;
    }

    public void setShipmentStatus(String shipmentStatus) {
        this.shipmentStatus = shipmentStatus;
    }

    public List<String> getRoutePath() {
        return routePath;
    }

    public void setRoutePath(List<String> routePath) {
        this.routePath = routePath;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public LocalDate getEstimatedDate() {
        return estimatedDate;
    }

    public void setEstimatedDate(LocalDate estimatedDate) {
        this.estimatedDate = estimatedDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(String carrierId) {
        this.carrierId = carrierId;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }
}
