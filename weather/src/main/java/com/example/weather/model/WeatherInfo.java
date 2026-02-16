package com.example.weather.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class WeatherInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pincode;
    private LocalDate date;
    private double temperature;
    private double humidity;
    private String description;
    private String source;

    // --- GETTERS ---
    public Long getId() { return id; }
    public String getPincode() { return pincode; }
    public LocalDate getDate() { return date; }
    public double getTemperature() { return temperature; }
    public double getHumidity() { return humidity; }
    public String getDescription() { return description; }
    public String getSource() { return source; }

    // --- SETTERS ---
    public void setPincode(String pincode) { this.pincode = pincode; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setTemperature(double temperature) { this.temperature = temperature; }
    public void setHumidity(double humidity) { this.humidity = humidity; }
    public void setDescription(String description) { this.description = description; }
    public void setSource(String source) { this.source = source; }
}
