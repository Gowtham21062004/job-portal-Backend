package com.devexpo.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.devexpo.demo.entity.SavedJobs;



public interface SavedJobsRepoN
extends JpaRepository<
        SavedJobs,
        Integer
> {

    // GET SAVED JOBS

    List<SavedJobs>

    findByJobSeekers_SeekerId(

            Integer id
    );

    // CHECK ALREADY SAVED

    Optional<SavedJobs>

    findByJobs_JobIdAndJobSeekers_SeekerId(

            Integer jobId,

            Integer seekerId
    );

    // COUNT SAVED JOBS

    Long countByJobSeekers_SeekerId(

            Integer seekerId
    );

    
}