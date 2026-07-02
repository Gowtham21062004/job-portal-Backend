package com.devexpo.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.ActiveSession;

public interface ActiveSessionRepo extends JpaRepository<ActiveSession, Integer> {

    Optional<ActiveSession>findByUserIdAndActive(Integer userId, Boolean active);
}
