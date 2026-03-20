package com.freightlink.controller;

import com.freightlink.dto.carrier.CarrierResponseDto;
import com.freightlink.dto.carrier.CreateCarrierRequestDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CarrierController {

    public ResponseEntity<Void> createCarrier(CreateCarrierRequestDto carrier);

    public ResponseEntity<List<CarrierResponseDto>> allCarriers();

    public ResponseEntity<Void> updateCarrier(String carrierId, CreateCarrierRequestDto carrier);

    public ResponseEntity<Void> deleteCarrier(String carrierId);

    public ResponseEntity<List<CarrierResponseDto>> allAvailableCarriers();

    public ResponseEntity<Void> toggleCarrierStatus(String carrierId);
}
