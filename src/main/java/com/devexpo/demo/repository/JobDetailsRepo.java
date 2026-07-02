package com.devexpo.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.jobDetails;

public interface JobDetailsRepo extends JpaRepository<jobDetails, Integer> {
  Optional<jobDetails> findByJob_JobId(Integer jobId);

  boolean existsByJob_JobId(Integer jobId);
}
