package com.freightlink.dto.booking;


import java.time.LocalDate;


public class AllBookingRepsonseDto {

    private String bookingId;
    private String mode;
    private String origin;
    private String destination;
    private double weight;
    private String status;
    private LocalDate date;

    public AllBookingRepsonseDto() {
    }

    public AllBookingRepsonseDto(String bookingId, String mode, String origin, String destination, double weight, String status, LocalDate date) {
        this.bookingId = bookingId;
        this.mode = mode;
        this.origin = origin;
        this.destination = destination;
        this.weight = weight;
        this.status = status;
        this.date = date;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
