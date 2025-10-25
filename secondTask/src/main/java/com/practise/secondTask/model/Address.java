package com.practise.secondTask.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {

    private Short houseno;
    private String village;
    private String district;
    private String state;
    private int pincode;

    public Short getHouseno() {
        return houseno;
    }

    public void setHouseno(Short houseno) {
        this.houseno = houseno;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getPincode() {
        return pincode;
    }

    public void setPincode(int pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "Address{" +
                "houseno=" + houseno +
                ", village='" + village + '\'' +
                ", district='" + district + '\'' +
                ", state='" + state + '\'' +
                ", pincode=" + pincode +
                '}';
    }
}
