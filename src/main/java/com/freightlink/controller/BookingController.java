package com.freightlink.controller;
import com.freightlink.dto.booking.AllBookingRepsonseDto;
import com.freightlink.dto.booking.BookingDto;
import com.freightlink.dto.booking.UpdateStatusRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface BookingController {

    public ResponseEntity<Void> addBooking(BookingDto booking);

    public ResponseEntity<List<AllBookingRepsonseDto>> allBookings();

    public ResponseEntity<AllBookingRepsonseDto> findByBookingId(String bookingId);

    public ResponseEntity<Page<AllBookingRepsonseDto>> getBookingsByCustomerId(String customerId, int page, int size);

    public ResponseEntity<Void> updateBookingStatus(UpdateStatusRequestDto res);

}
