package com.devexpo.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.state;

public interface stateRepo extends JpaRepository<state, Integer> {
          List<state> findByCountryId(int countryId);
}
