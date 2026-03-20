package com.freightlink.dto.carrier;




public class CarrierResponseDto {
    private String carrierId;
    private String carrierName;
    private String mode;
    private String status;

    public CarrierResponseDto() {
    }

    public CarrierResponseDto(String carrierId, String carrierName, String mode, String status) {
        this.carrierId = carrierId;
        this.carrierName = carrierName;
        this.mode = mode;
        this.status = status;
    }

    public String getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(String carrierId) {
        this.carrierId = carrierId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
