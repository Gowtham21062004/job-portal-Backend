package com.devexpo.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.Education;

public interface EducationRepo extends JpaRepository<Education, Integer> {

}
