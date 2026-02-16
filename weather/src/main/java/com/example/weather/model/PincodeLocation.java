package com.example.weather.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PincodeLocation {

    @Id
    private String pincode;
    private double latitude;
    private double longitude;

    // GETTERS
    public String getPincode() { return pincode; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    // SETTERS
    public void setPincode(String pincode) { this.pincode = pincode; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
