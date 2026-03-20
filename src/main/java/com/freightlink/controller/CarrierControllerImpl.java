package com.freightlink.controller;

import com.freightlink.dto.carrier.CarrierResponseDto;
import com.freightlink.dto.carrier.CreateCarrierRequestDto;
import com.freightlink.service.CarrierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CarrierControllerImpl implements CarrierController {

    private final CarrierService carrierService;

    public CarrierControllerImpl(CarrierService carrierService) {
        this.carrierService = carrierService;
    }


    @Override
    @PostMapping("/admin/carrier")
    public ResponseEntity<Void> createCarrier(@Valid @RequestBody CreateCarrierRequestDto carrier) {
        carrierService.createCarrier(carrier);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    @GetMapping("/admin/carrier")
    public ResponseEntity<List<CarrierResponseDto>> allCarriers(){
        List<CarrierResponseDto> carriers = carrierService.allCarriers();

        return ResponseEntity.ok(carriers);
    }

    @Override
    @PutMapping("/admin/carrier/{carrierId}")
    public ResponseEntity<Void> updateCarrier(@PathVariable String carrierId, @Valid @RequestBody CreateCarrierRequestDto carrier) {
        carrierService.updateCarrier(carrierId, carrier);
        return ResponseEntity.ok().build();
    }

    @Override
    @DeleteMapping("/admin/carrier/{carrierId}")
    public ResponseEntity<Void> deleteCarrier(@PathVariable String carrierId) {
        carrierService.deleteCarrier(carrierId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    @GetMapping("/admin/carrier/available")
    public ResponseEntity<List<CarrierResponseDto>> allAvailableCarriers() {
        List<CarrierResponseDto> carriers = carrierService.allAvailableCarriers();

        return ResponseEntity.ok(carriers);
    }

    @Override
    @PatchMapping("/admin/carrier/{carrierId}")
    public ResponseEntity<Void> toggleCarrierStatus(@PathVariable String carrierId) {
        carrierService.toggleCarrierStatus(carrierId);

        return ResponseEntity.ok().build();
    }
}
