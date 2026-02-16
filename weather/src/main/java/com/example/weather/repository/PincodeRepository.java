package com.example.weather.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.weather.model.PincodeLocation;

public interface PincodeRepository 
        extends JpaRepository<PincodeLocation, String> {

    Optional<PincodeLocation> findByPincode(String pincode);
}

