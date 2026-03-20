package com.freightlink.controller;

import com.freightlink.dto.shipment.CreateShipmentDto;
import com.freightlink.dto.shipment.ShipmentResponseDto;
import com.freightlink.service.ShipmentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ShipmentControllerImpl implements ShipmentController{

    private final ShipmentService shipmentService;

    public ShipmentControllerImpl(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }


    @Override
    @PostMapping("/admin/shipment")
    public ResponseEntity<Void> createShipment(@Valid @RequestBody CreateShipmentDto shipment) {
        shipmentService.createShipment(shipment);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    @GetMapping("/customer/cities/{mode}")
    public ResponseEntity<List<String>> getAllCities(@PathVariable String mode) {
        return ResponseEntity.ok(shipmentService.getAllCities(mode));
    }

    @Override
    @GetMapping("/admin/shipments")
    public ResponseEntity<Page<ShipmentResponseDto>> getAllShipments(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
        return ResponseEntity.ok(shipmentService.getAllShipments(page, size));
    }

    @Override
    @GetMapping("/customer/shipment/{customerId}")
    public ResponseEntity<Page<ShipmentResponseDto>> getAllShipmentOfCustomer(@PathVariable String customerId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "3") int size) {
        return ResponseEntity.ok(shipmentService.getAllShipmentOfCustomer(customerId,page, size));
    }

    @Override
    @PostMapping("/admin/shipment/{shipmentId}")
    public ResponseEntity<Void> nextCheckPoint(@PathVariable String shipmentId) {
        shipmentService.nextCheckPoint(shipmentId);

        return ResponseEntity.ok().build();
    }
}
