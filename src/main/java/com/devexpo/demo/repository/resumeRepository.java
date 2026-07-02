package com.devexpo.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.resumes;

public interface resumeRepository extends JpaRepository<resumes, Integer> {
  

    // ✅ FIXED
Optional<resumes> findTopByJobSeekersSeekerIdOrderByUploadedDateDesc(Integer seekerId);


}
