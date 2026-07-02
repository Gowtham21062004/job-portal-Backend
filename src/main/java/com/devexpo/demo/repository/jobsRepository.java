package com.devexpo.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devexpo.demo.entity.jobs;

public interface jobsRepository extends JpaRepository<jobs, Integer>{
   

   List<jobs> findByLocation(String location);

    List<jobs> findBySalary(String salary);

    List<jobs> findByskillsrequiredContaining(String skillsrequired);

     List<jobs> findByLocationAndSkillsrequiredContaining(String location, String skillsrequired);
     
    @Query("SELECT j FROM jobs j WHERE j.recruiters.recruiterId = :id")
    List<jobs> findJobsByRecruiter(@Param("id") Integer recruiterId);



@Query("""
SELECT j FROM jobs j
WHERE 
(:keyword IS NULL OR 
  LOWER(TRIM(j.jobTitle)) LIKE LOWER(CONCAT('%', TRIM(:keyword), '%')))
AND
(:location IS NULL OR 
  (j.district IS NOT NULL AND 
   LOWER(TRIM(j.district.name)) LIKE LOWER(CONCAT('%', TRIM(:location), '%'))))
""")
List<jobs> searchJobs(@Param("keyword") String keyword,
                      @Param("location") String location);
 @Query("SELECT DISTINCT j.jobTitle FROM jobs j")
List<String> findDistinctJobTitles();


@Query("SELECT DISTINCT j.district.name FROM jobs j WHERE j.district IS NOT NULL")
List<String> findDistinctDistricts();
 List<jobs> findTop8ByOrderByPostedDateDesc();
}
