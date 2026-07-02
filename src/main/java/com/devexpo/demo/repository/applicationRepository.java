package com.devexpo.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devexpo.demo.entity.applications;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.entity.jobs;

public interface applicationRepository extends JpaRepository<applications, Integer>{
 List<applications> findByJobSeekersSeekerId(Integer seekerId);

  Optional<applications> findByJobAndJobSeekers(jobs job, jobSeekers seeker);

 @Query("SELECT a FROM applications a " +
       "LEFT JOIN FETCH a.job j " +
       "LEFT JOIN FETCH a.jobSeekers s " +
       "LEFT JOIN FETCH a.resume r")
List<applications> findAllWithResume();

 @Query("""
    SELECT a FROM applications a
    LEFT JOIN FETCH a.resume
    WHERE a.job.recruiters.recruiterId = :recruiterId
""")
List<applications> findByRecruiterIdWithResume(@Param("recruiterId") Integer recruiterId);

}
