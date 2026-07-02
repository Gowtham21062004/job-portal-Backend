package com.devexpo.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.entity.country;
import com.devexpo.demo.entity.district;
import com.devexpo.demo.entity.state;
import com.devexpo.demo.repository.countryRepo;
import com.devexpo.demo.repository.districtRepo;
import com.devexpo.demo.repository.stateRepo;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class LocationController {

    @Autowired
    private countryRepo countryRepo;

    @Autowired
    private stateRepo stateRepo;

    @Autowired
    private districtRepo districtRepo;

    @GetMapping("/countries")
    public List<country> getCountries() {
        return countryRepo.findAll();
    }

    @GetMapping("/states/{countryId}")
    public List<state> getStates(@PathVariable int countryId) {
        return stateRepo.findByCountryId(countryId);
    }

   
    @GetMapping("/districts/{stateId}")
    public List<district> getDistricts(@PathVariable int stateId) {
        return districtRepo.findByStateId(stateId);
    }
}