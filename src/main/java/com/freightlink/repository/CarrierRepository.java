package com.freightlink.repository;

import com.freightlink.entity.Carrier;
import com.freightlink.entity.type.CarrierStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarrierRepository extends JpaRepository<Carrier,String> {

    public Carrier findByCarrierId(String carrierId);

    public List<Carrier> findByStatus(CarrierStatus status);
}
