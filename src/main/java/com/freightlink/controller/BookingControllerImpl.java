package com.freightlink.controller;
import com.freightlink.dto.booking.AllBookingRepsonseDto;
import com.freightlink.dto.booking.BookingDto;
import com.freightlink.dto.booking.UpdateStatusRequestDto;
import com.freightlink.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class BookingControllerImpl implements BookingController {
    private final BookingService bookingService;

    public BookingControllerImpl(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Override
    @PostMapping("/customer/booking")
    public ResponseEntity<Void> addBooking(@Valid @RequestBody BookingDto booking) {
        bookingService.addBooking(booking);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    @GetMapping("/admin/booking")
    public ResponseEntity<List<AllBookingRepsonseDto>> allBookings() {

        List<AllBookingRepsonseDto> bookings = bookingService.allBookings();
        return ResponseEntity.ok(bookings);
    }

    @Override
    @GetMapping("/customer/booking/{bookingId}")
    public ResponseEntity<AllBookingRepsonseDto> findByBookingId(@PathVariable String bookingId) {

        AllBookingRepsonseDto booking = bookingService.findByBookingId(bookingId);
        return ResponseEntity.ok(booking);
    }

    @Override
    @GetMapping("customer/bookings/{customerId}")
    public ResponseEntity<Page<AllBookingRepsonseDto>> getBookingsByCustomerId(@PathVariable String customerId,@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
//        String customerId = "6f0ccd7b-9714-4001-b88b-68903f21a603";
        Page<AllBookingRepsonseDto> bookings = bookingService.getBookingsByCustomerId(customerId, page, size);

        return ResponseEntity.ok(bookings);
    }

    @Override
    @PatchMapping("/customer/booking")
    public ResponseEntity<Void> updateBookingStatus(@Valid @RequestBody UpdateStatusRequestDto res) {
        bookingService.updateBookingStatus(res);

        return ResponseEntity.ok().build();
    }
}
