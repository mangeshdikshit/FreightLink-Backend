package com.freightlink.service;
import com.freightlink.dto.booking.AllBookingRepsonseDto;
import com.freightlink.dto.booking.BookingDto;
import com.freightlink.dto.booking.UpdateStatusRequestDto;
import com.freightlink.entity.Booking;
import com.freightlink.entity.Customer;
import com.freightlink.entity.type.BookingStatus;
import com.freightlink.entity.type.PreferredMode;
import com.freightlink.exception.BusinessException;
import com.freightlink.repository.BookingRepository;
import com.freightlink.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;

    public BookingServiceImpl(BookingRepository bookingRepository, CustomerRepository customerRepository) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public void addBooking(BookingDto booking) {

        PreferredMode mode;

        if(booking.getMode().equals("ROAD")){
            mode = PreferredMode.ROAD;
        }
        else if(booking.getMode().equals("RAIL")){
            mode = PreferredMode.RAIL;
        }
        else{
            mode = PreferredMode.SEA;
        }

        Customer cust = customerRepository.findById(booking.getCustomerId()).orElseThrow();



        Booking book = new Booking(booking.getOrigin(), booking.getDestination(), mode, booking.getWeight(), BookingStatus.BOOKED, LocalDate.now(), cust);

        cust.addBooking(book);

        bookingRepository.save(book);
    }

    @Override
    public List<AllBookingRepsonseDto> allBookings() {

        List<Booking> books = bookingRepository.findByStatusOrderByDateDesc(BookingStatus.BOOKED);

        List<AllBookingRepsonseDto> bookings = new ArrayList<>();

        for(Booking book : books){
            AllBookingRepsonseDto temp = new AllBookingRepsonseDto();

            String mode;

            if(book.getMode() == PreferredMode.SEA){
                mode = "SEA";
            }
            else if(book.getMode() == PreferredMode.RAIL){
                mode = "RAIL";
            }
            else{
                mode = "ROAD";
            }

            String bookingStatus;

            if(book.getStatus() == BookingStatus.BOOKED){
                bookingStatus = "BOOKED";
            }
            else if(book.getStatus() == BookingStatus.ASSIGNED){
                bookingStatus = "ASSIGNED";
            }
            else{
                bookingStatus = "CANCELLED";
            }




            temp.setBookingId(book.getBookingId());
            temp.setMode(mode);
            temp.setOrigin(book.getOrigin());
            temp.setDestination(book.getDestination());
            temp.setWeight(book.getWeight());
            temp.setStatus(bookingStatus);
            temp.setDate(book.getDate());



            bookings.add(temp);

        }

        return bookings;
    }

    @Override
    public AllBookingRepsonseDto findByBookingId(String bookingId) {

        Booking book = bookingRepository.findByBookingId(bookingId);

        AllBookingRepsonseDto resBooking = new AllBookingRepsonseDto();

        String mode;

        if(book.getMode() == PreferredMode.SEA){
            mode = "SEA";
        }
        else if(book.getMode() == PreferredMode.RAIL){
            mode = "RAIL";
        }
        else{
            mode = "ROAD";
        }

        String bookingStatus;

        if(book.getStatus() == BookingStatus.BOOKED){
            bookingStatus = "BOOKED";
        }
        else if(book.getStatus() == BookingStatus.ASSIGNED){
            bookingStatus = "ASSIGNED";
        }
        else{
            bookingStatus = "CANCELLED";
        }




        resBooking.setBookingId(book.getBookingId());
        resBooking.setMode(mode);
        resBooking.setOrigin(book.getOrigin());
        resBooking.setDestination(book.getDestination());
        resBooking.setWeight(book.getWeight());
        resBooking.setStatus(bookingStatus);
        resBooking.setDate(book.getDate());

        return resBooking;
    }


    @Override
    public Page<AllBookingRepsonseDto> getBookingsByCustomerId(String customerId, int page, int size) {

//        Customer cust = customerRepository.findByCustomerId(customerId);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").descending()
        );


        Page<Booking> books = bookingRepository.findByCustomer_customerIdOrderByDateDesc(customerId, pageable);


        return books.map(book -> {
            AllBookingRepsonseDto temp = new AllBookingRepsonseDto();

            temp.setBookingId(book.getBookingId());
            temp.setMode(book.getMode().name());
            temp.setOrigin(book.getOrigin());
            temp.setDestination(book.getDestination());
            temp.setWeight(book.getWeight());
            temp.setStatus(book.getStatus().name());
            temp.setDate(book.getDate());

            return temp;
        });





//        List<AllBookingRepsonseDto> bookings = new ArrayList<>();
//
//        for(Booking book : books){
//            AllBookingRepsonseDto temp = new AllBookingRepsonseDto();
//
//            String mode;
//
//            if(book.getMode() == PreferredMode.SEA){
//                mode = "SEA";
//            }
//            else if(book.getMode() == PreferredMode.RAIL){
//                mode = "RAIL";
//            }
//            else{
//                mode = "ROAD";
//            }
//
//            String bookingStatus;
//
//            if(book.getStatus() == BookingStatus.BOOKED){
//                bookingStatus = "BOOKED";
//            }
//            else if(book.getStatus() == BookingStatus.ASSIGNED){
//                bookingStatus = "ASSIGNED";
//            }
//            else{
//                bookingStatus = "CANCELLED";
//            }
//
//
//
//
//            temp.setBookingId(book.getBookingId());
//            temp.setMode(mode);
//            temp.setOrigin(book.getOrigin());
//            temp.setDestination(book.getDestination());
//            temp.setWeight(book.getWeight());
//            temp.setStatus(bookingStatus);
//            temp.setDate(book.getDate());
//
//
//
//            bookings.add(temp);
//
//        }
//
//        return bookings;

    }

    @Override
    @Transactional
    public void updateBookingStatus(UpdateStatusRequestDto res) {
        Booking book = bookingRepository.findByBookingId(res.getBookingId());

        BookingStatus status;

        if(res.getStatus().equals("ASSIGNED")){
            status = BookingStatus.ASSIGNED;
        }
        else{
            status = BookingStatus.CANCELLED;
        }


        book.setStatus(status);

    }
}
