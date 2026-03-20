package com.freightlink.service;

import com.freightlink.dto.shipment.CreateShipmentDto;
import com.freightlink.dto.shipment.ShipmentResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ShipmentService {

    public void createShipment(CreateShipmentDto shipment);

    public List<String> getAllCities(String mode);

    public Page<ShipmentResponseDto> getAllShipments(int page, int size);

    public Page<ShipmentResponseDto> getAllShipmentOfCustomer(String customerId, int page, int size);

    public void nextCheckPoint(String shipmentId);
}
