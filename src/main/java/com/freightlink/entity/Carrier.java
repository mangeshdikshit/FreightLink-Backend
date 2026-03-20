package com.freightlink.entity;

import com.freightlink.entity.type.CarrierStatus;
import com.freightlink.entity.type.PreferredMode;
import jakarta.persistence.*;


import java.util.List;

@Entity
@Table(name = "carrier")
public class Carrier {

    @Id
    @GeneratedValue
    @org.hibernate.annotations.UuidGenerator
    @Column(name = "carrier_id", length = 36, nullable = false, updatable = false)
    private String carrierId;

    @Column(name = "carrier_name", nullable = false, length = 30)
    private String carrierName;

    @Column(name = "mode", nullable = false)
    @Enumerated(EnumType.STRING)
    private PreferredMode mode;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private CarrierStatus status;

    @OneToMany(mappedBy = "carrier")
    private List<Shipment> shipment;



    public Carrier() {
    }

    public Carrier(String carrierName, PreferredMode mode, CarrierStatus status) {
        this.carrierName = carrierName;
        this.mode = mode;
        this.status = status;
    }

    public void addShipment(Shipment shipment){
        this.shipment.add(shipment);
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

    public PreferredMode getMode() {
        return mode;
    }

    public void setMode(PreferredMode mode) {
        this.mode = mode;
    }

    public CarrierStatus getStatus() {
        return status;
    }

    public void setStatus(CarrierStatus status) {
        this.status = status;
    }

    public List<Shipment> getShipment() {
        return shipment;
    }

}
