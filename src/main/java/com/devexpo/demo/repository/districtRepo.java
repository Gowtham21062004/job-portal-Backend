package com.devexpo.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.district;

public interface districtRepo extends JpaRepository<district, Integer>{
    List<district> findByStateId(int stateId);
}
