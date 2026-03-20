package com.freightlink.dto.shipment;


import jakarta.validation.constraints.NotBlank;

public class CreateShipmentDto {
    @NotBlank(message = "Booking Id is Required!")
    private String bookingId;

    @NotBlank(message = "Carrier Id is Required")
    private String carrierId;

    public CreateShipmentDto() {
    }

    public CreateShipmentDto(String bookingId, String carrierId) {
        this.bookingId = bookingId;
        this.carrierId = carrierId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(String carrierId) {
        this.carrierId = carrierId;
    }
}
