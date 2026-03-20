package com.freightlink.dto.booking;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookingDto {

    private String customerId;           // remove when implementing JWT

    @NotBlank(message = "Mode is required!")
    private String mode;

    @NotBlank(message = "Origin is Required!")
    private String origin;

    @NotBlank(message = "Destination is Required!")
    private String destination;

    @Positive(message = "Weight must be Positive")
    @NotNull(message = "Weight is Required")
    private Double weight;

    public BookingDto() {
    }

    public BookingDto(String customerId, String mode, String origin, String destination, Double weight) {
        this.customerId = customerId;
        this.mode = mode;
        this.origin = origin;
        this.destination = destination;
        this.weight = weight;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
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

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }
}
