package com.freightlink.service;
import com.freightlink.dto.booking.AllBookingRepsonseDto;
import com.freightlink.dto.booking.BookingDto;
import com.freightlink.dto.booking.UpdateStatusRequestDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BookingService {
    public void addBooking(BookingDto booking);

    public List<AllBookingRepsonseDto> allBookings();

    public AllBookingRepsonseDto findByBookingId(String bookingId);

    public Page<AllBookingRepsonseDto> getBookingsByCustomerId(String customerId, int page, int size);

    public void updateBookingStatus(UpdateStatusRequestDto res);
}
