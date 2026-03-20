package com.freightlink.dto.invoice;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


public class InvoiceReponseDto {
    private String invoiceId;
    private String paymentStatus;
    private LocalDate invoiceDate;

    private String customerName;
    private String email;
    private String mobile;

    private String bookingId;
    private String origin;
    private String destination;
    private String mode;
    private double weight;
    private LocalDate bookingDate;

    private double price;
    private double totalDistance;


    public InvoiceReponseDto() {
    }

    public InvoiceReponseDto(String invoiceId, String paymentStatus, LocalDate invoiceDate, String customerName, String email, String mobile, String bookingId, String origin, String destination, String mode, double weight, LocalDate bookingDate, double price, double totalDistance) {
        this.invoiceId = invoiceId;
        this.paymentStatus = paymentStatus;
        this.invoiceDate = invoiceDate;
        this.customerName = customerName;
        this.email = email;
        this.mobile = mobile;
        this.bookingId = bookingId;
        this.origin = origin;
        this.destination = destination;
        this.mode = mode;
        this.weight = weight;
        this.bookingDate = bookingDate;
        this.price = price;
        this.totalDistance = totalDistance;
    }


    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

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

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }
}
