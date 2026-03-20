package com.freightlink.entity;

import com.freightlink.entity.type.ShipmentStatus;
import jakarta.persistence.*;
import lombok.Cleanup;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "shipment")
public class Shipment {

    @Id
    @GeneratedValue
    @org.hibernate.annotations.UuidGenerator
    @Column(name = "shipment_id", length = 36, nullable = false, updatable = false)
    private String shipmentId;

    @OneToOne
    @JoinColumn(name = "booking", nullable = false)
    private Booking booking;

    @ManyToOne
    @JoinColumn(name = "carrier", nullable = false)
    private Carrier carrier;

    @Column(name = "current_location", length = 40, nullable = false)
    private String currentLocation;

    @Column(name = "shipment_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;

    @Column(name = "route_path", length = 2000, nullable = false)
    private String routePath;

    @Column(name = "total_distance", nullable = false)
    private double totalDistance;

    @Column(name = "date", nullable = false, updatable = false)
    private LocalDateTime date;

    @Column(name = "estimated_date", nullable = false)
    private LocalDate estimatedDate;

    @Column(name = "price", nullable = false)
    private Double price;

    @OneToOne(mappedBy = "shipment")
    private Invoice invoice;


    public Shipment() {
    }

    public Shipment(Booking booking, Carrier carrier, String currentLocation, ShipmentStatus status, String routePath, double totalDistance, LocalDateTime date, LocalDate estimatedDate, Double price, Invoice invoice) {
        this.booking = booking;
        this.carrier = carrier;
        this.currentLocation = currentLocation;
        this.status = status;
        this.routePath = routePath;
        this.totalDistance = totalDistance;
        this.date = date;
        this.estimatedDate = estimatedDate;
        this.price = price;
        this.invoice = invoice;
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public Carrier getCarrier() {
        return carrier;
    }

    public void setCarrier(Carrier carrier) {
        this.carrier = carrier;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public void setStatus(ShipmentStatus status) {
        this.status = status;
    }

    public String getRoutePath() {
        return routePath;
    }

    public void setRoutePath(String routePath) {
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }
}
