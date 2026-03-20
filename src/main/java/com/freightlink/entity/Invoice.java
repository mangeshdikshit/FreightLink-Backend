package com.freightlink.entity;

import com.freightlink.entity.type.PaymentStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue
    @org.hibernate.annotations.UuidGenerator
    @Column(name = "invoice_id", length = 36, nullable = false, updatable = false)
    private String invoiceId;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Column(name = "invoiceDate", nullable = false, updatable = false)
    private LocalDate invoiceDate;

    @OneToOne
    @JoinColumn(name = "booking", nullable = false)
    private Booking booking;

    @OneToOne
    @JoinColumn(name = "shipment", nullable = false)
    private Shipment shipment;

    public Invoice() {
    }

    public Invoice(PaymentStatus status, LocalDate invoiceDate, Booking booking, Shipment shipment) {
        this.status = status;
        this.invoiceDate = invoiceDate;
        this.booking = booking;
        this.shipment = shipment;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }


}
