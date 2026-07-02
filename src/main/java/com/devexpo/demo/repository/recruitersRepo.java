package com.devexpo.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devexpo.demo.entity.Recruiters;

public interface recruitersRepo extends JpaRepository<Recruiters, Integer> {
    @Query("SELECT r FROM Recruiters r WHERE r.users.role = 'recruiter'")
    List<Recruiters> findOnlyRecruiters();

    @Query("SELECT r FROM Recruiters r WHERE r.users.userId = :userId")
    Recruiters findByUserId(@Param("userId") Integer userId);

   Optional<Recruiters>
findByUsers_UserId(Integer userId);

}
