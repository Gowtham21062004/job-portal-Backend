package com.devexpo.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.country;

public interface countryRepo extends JpaRepository<country, Integer>{

}
