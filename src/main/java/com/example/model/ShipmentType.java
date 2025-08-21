package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Objects;

@Entity
public class ShipmentType {
    @Id
    @GeneratedValue
    @Column(name="ship_id_col")
    private Integer id;
    @Column(name="ship_Mode_col")
    private String shipMode;
    @Column(name = "ship_code_col")
    private String shipCode;
    @Column(name = "enable_ship_col")
    private String enableShip;
    @Column(name = "ship_Grad_col")
    private String shipGrad;
    @Column(name = "ship_Desc_col")
    private String  shipDesc;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getShipMode() {
        return shipMode;
    }

    public void setShipMode(String shipMode) {
        this.shipMode = shipMode;
    }

    public String getShipCode() {
        return shipCode;
    }

    public void setShipCode(String shipCode) {
        this.shipCode = shipCode;
    }

    public String getEnableShip() {
        return enableShip;
    }

    public void setEnableShip(String enableShip) {
        this.enableShip = enableShip;
    }

    public String getShipGrad() {
        return shipGrad;
    }

    public void setShipGrad(String shipGrad) {
        this.shipGrad = shipGrad;
    }

    public String getShipDesc() {
        return shipDesc;
    }

    public void setShipDesc(String shipDesc) {
        this.shipDesc = shipDesc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ShipmentType that = (ShipmentType) o;
        return Objects.equals(id, that.id) && Objects.equals(shipMode, that.shipMode) && Objects.equals(shipCode, that.shipCode) && Objects.equals(enableShip, that.enableShip) && Objects.equals(shipGrad, that.shipGrad) && Objects.equals(shipDesc, that.shipDesc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, shipMode, shipCode, enableShip, shipGrad, shipDesc);
    }

    @Override
    public String toString() {
        return "ShipmentType{" +
                "id=" + id +
                ", shipMode='" + shipMode + '\'' +
                ", shipCode='" + shipCode + '\'' +
                ", enableShip='" + enableShip + '\'' +
                ", shipGrad='" + shipGrad + '\'' +
                ", shipDesc='" + shipDesc + '\'' +
                '}';
    }
}
