package com.freightlink.service;

import com.freightlink.dto.carrier.CarrierResponseDto;
import com.freightlink.dto.carrier.CreateCarrierRequestDto;

import java.util.List;

public interface CarrierService {

    public void createCarrier(CreateCarrierRequestDto carrier);

    public List<CarrierResponseDto> allCarriers();

    public void updateCarrier(String carrierId, CreateCarrierRequestDto carrier);

    public void deleteCarrier(String carrierId);

    public List<CarrierResponseDto> allAvailableCarriers();

    public void toggleCarrierStatus(String carrierId);
}
