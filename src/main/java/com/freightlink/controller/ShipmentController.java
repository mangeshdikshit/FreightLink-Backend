package com.freightlink.controller;

import com.freightlink.dto.shipment.CreateShipmentDto;
import com.freightlink.dto.shipment.ShipmentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ShipmentController {

    public ResponseEntity<Void> createShipment(CreateShipmentDto shipment);

    public ResponseEntity<List<String>> getAllCities(String mode);

    public ResponseEntity<Page<ShipmentResponseDto>> getAllShipments(int page, int size);

    public ResponseEntity<Page<ShipmentResponseDto>> getAllShipmentOfCustomer(String customerId,int page, int size);

    public ResponseEntity<Void> nextCheckPoint(String shipmentId);
}
