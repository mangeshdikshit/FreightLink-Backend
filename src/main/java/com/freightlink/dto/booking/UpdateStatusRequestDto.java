package com.freightlink.dto.booking;

import jakarta.validation.constraints.NotBlank;



public class UpdateStatusRequestDto {
    @NotBlank(message = "Booking Id is required!")
    private String bookingId;

    @NotBlank(message = "Status is required!")
    private String status;

    public UpdateStatusRequestDto() {
    }

    public UpdateStatusRequestDto(String bookingId, String status) {
        this.bookingId = bookingId;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
