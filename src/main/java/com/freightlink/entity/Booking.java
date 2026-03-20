package com.freightlink.entity;
import com.freightlink.entity.type.BookingStatus;
import com.freightlink.entity.type.PreferredMode;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue
    @org.hibernate.annotations.UuidGenerator
    @Column(name = "booking_id", length = 36, nullable = false, updatable = false)
    private String bookingId;

    @Column(name = "origin", length = 40, nullable = false)
    private String origin;

    @Column(name = "destination", length = 40, nullable = false)
    private String destination;

    @Column(name = "mode", nullable = false)
    @Enumerated(EnumType.STRING)
    private PreferredMode mode;

    @Column(name = "weight", nullable = false)
    private Double weight;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "customer", nullable = false)
    private Customer customer;

    @OneToOne(mappedBy = "booking")
    private Shipment shipment;

    @OneToOne(mappedBy = "booking")
    private Invoice invoice;




    public Booking() {
    }

    public Booking(String origin, String destination, PreferredMode mode, Double weight, BookingStatus status, LocalDate date, Customer customer) {
        this.origin = origin;
        this.destination = destination;
        this.mode = mode;
        this.weight = weight;
        this.status = status;
        this.date = date;
        this.customer = customer;
    }

//    public void addShipment(Shipment shipment){
//        this.shipment = shipment;
//    }


    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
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

    public PreferredMode getMode() {
        return mode;
    }

    public void setMode(PreferredMode mode) {
        this.mode = mode;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }


}
