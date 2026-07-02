package com.devexpo.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="states")
public class state {
  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;

     String name;
    
    @Column(name = "country_id")
    Integer countryId;

    public state() {
    }

    public state(Integer id, String name, Integer countryId) {
        this.id = id;
        this.name = name;
        this.countryId = countryId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountry_id(Integer countryId) {
        this.countryId = countryId;
    }

     
}
