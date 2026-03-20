package com.freightlink.repository;

import com.freightlink.entity.Shipment;
import com.freightlink.entity.type.PreferredMode;
import com.freightlink.entity.type.ShipmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ShipmentRepository extends JpaRepository<Shipment, String> {
    public Page<Shipment> findByBooking_customer_customerIdOrderByDateDesc(String customerId, Pageable pageable);

    public Page<Shipment> findAll(Pageable pageable);

    public Shipment findByShipmentId(String shipmentId);

    public long countByBooking_mode(PreferredMode mode);

    @Query("SELECT SUM(s.price) FROM Shipment s")
    public double sumPrice();

    @Query("SELECT SUM(s.totalDistance) FROM Shipment s")
    public double sumDistance();
}
