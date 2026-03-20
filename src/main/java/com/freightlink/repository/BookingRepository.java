package com.freightlink.repository;
import com.freightlink.entity.Booking;
import com.freightlink.entity.type.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, String> {

    public Booking findByBookingId(String bookingId);

    public Page<Booking> findByCustomer_customerIdOrderByDateDesc(String customerId, Pageable pageable);

    public List<Booking> findByStatusOrderByDateDesc(BookingStatus status);
}
