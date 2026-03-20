package com.freightlink.service;

import com.freightlink.controller.CarrierController;
import com.freightlink.dto.carrier.CarrierResponseDto;
import com.freightlink.dto.carrier.CreateCarrierRequestDto;
import com.freightlink.entity.Carrier;
import com.freightlink.entity.type.CarrierStatus;
import com.freightlink.entity.type.PreferredMode;
import com.freightlink.repository.CarrierRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarrierServiceImpl implements CarrierService {

    private final CarrierRepository carrierRepository;


    public CarrierServiceImpl(CarrierRepository carrierRepository) {
        this.carrierRepository = carrierRepository;
    }

    @Override
    public void createCarrier(CreateCarrierRequestDto carrier) {

        PreferredMode mode;
        if(carrier.getMode().equals("ROAD")){
            mode = PreferredMode.ROAD;
        }
        else if(carrier.getMode().equals("RAIL")){
            mode = PreferredMode.RAIL;
        }
        else{
            mode = PreferredMode.SEA;
        }



        Carrier carrier1 = new Carrier(carrier.getCarrierName(),mode,CarrierStatus.AVAILABLE);

        carrierRepository.save(carrier1);
    }

    @Override
    public List<CarrierResponseDto> allCarriers() {

        List<Carrier> carriers = carrierRepository.findAll();

        List<CarrierResponseDto> carrierRes = new ArrayList<>();

        for(Carrier carrier : carriers){
            CarrierResponseDto temp = new CarrierResponseDto();

            String mode;
            if(carrier.getMode() == PreferredMode.RAIL){
                mode = "RAIL";
            }
            else if(carrier.getMode() == PreferredMode.SEA){
                mode = "SEA";
            }
            else{
                mode = "ROAD";
            }

            String status;
            if(carrier.getStatus() == CarrierStatus.AVAILABLE){
                status = "AVAILABLE";
            }
            else{
                status = "UNAVAILABLE";
            }


            temp.setCarrierId(carrier.getCarrierId());
            temp.setCarrierName(carrier.getCarrierName());
            temp.setMode(mode);
            temp.setStatus(status);

            carrierRes.add(temp);


        }


        return carrierRes;
    }


    @Override
    @Transactional
    public void updateCarrier(String carrierId, CreateCarrierRequestDto carrier) {
        Carrier carrier1 = carrierRepository.findByCarrierId(carrierId);

        PreferredMode mode;
        if(carrier.getMode().equals("ROAD")){
            mode = PreferredMode.ROAD;
        }
        else if(carrier.getMode().equals("RAIL")){
            mode= PreferredMode.RAIL;
        }
        else{
            mode = PreferredMode.SEA;
        }



        carrier1.setCarrierName(carrier.getCarrierName());
        carrier1.setMode(mode);
        carrier1.setStatus(CarrierStatus.AVAILABLE);





    }

    @Override
    public void deleteCarrier(String carrierId) {
        Carrier carrier = carrierRepository.findByCarrierId(carrierId);

        carrierRepository.delete(carrier);
    }

    @Override
    public List<CarrierResponseDto> allAvailableCarriers() {

        List<Carrier> carriers = carrierRepository.findByStatus(CarrierStatus.AVAILABLE);

        List<CarrierResponseDto> carrierRes = new ArrayList<>();

        for(Carrier carrier : carriers){
            CarrierResponseDto temp = new CarrierResponseDto();

            String mode;
            if(carrier.getMode() == PreferredMode.RAIL){
                mode = "RAIL";
            }
            else if(carrier.getMode() == PreferredMode.SEA){
                mode = "SEA";
            }
            else{
                mode = "ROAD";
            }

            String status;
            if(carrier.getStatus() == CarrierStatus.AVAILABLE){
                status = "AVAILABLE";
            }
            else{
                status = "UNAVAILABLE";
            }


            temp.setCarrierId(carrier.getCarrierId());
            temp.setCarrierName(carrier.getCarrierName());
            temp.setMode(mode);
            temp.setStatus(status);

            carrierRes.add(temp);


        }


        return carrierRes;

    }

    @Override
    @Transactional
    public void toggleCarrierStatus(String carrierId) {
        Carrier carrier = carrierRepository.findByCarrierId(carrierId);

        if(carrier.getStatus() == CarrierStatus.AVAILABLE){
            carrier.setStatus(CarrierStatus.UNAVAILABLE);
        }
        else{
            carrier.setStatus(CarrierStatus.AVAILABLE);
        }
    }
}
