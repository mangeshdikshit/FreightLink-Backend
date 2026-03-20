package com.freightlink.dto.carrier;


import jakarta.validation.constraints.NotBlank;

public class CreateCarrierRequestDto {

    @NotBlank(message = "Carrier Name is Required")
    private String carrierName;

    @NotBlank(message = "Mode is Required")
    private String mode;

    public CreateCarrierRequestDto() {
    }

    public CreateCarrierRequestDto(String carrierName, String mode) {
        this.carrierName = carrierName;
        this.mode = mode;
    }

    public String getCarrierName() {
        return carrierName;
    }

    public void setCarrierName(String carrierName) {
        this.carrierName = carrierName;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
