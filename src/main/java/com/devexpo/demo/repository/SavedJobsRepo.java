package com.devexpo.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devexpo.demo.entity.SavesJobs;

import jakarta.transaction.Transactional;

public interface SavedJobsRepo extends JpaRepository<SavesJobs,Integer>{

    List<SavesJobs>
    findBySeeker_SeekerId(
        Integer seekerId
    );

    long countBySeeker_SeekerId(
        Integer seekerId
    );

    boolean existsBySeeker_SeekerIdAndJob_JobId(

Integer seekerId,

Integer jobId
);

 @Transactional

    @Modifying

    @Query(

"DELETE FROM SavedJobs s WHERE s.jobs.jobId = :jobId"

    )

    void deleteByJobId(

            @Param("jobId")
            Integer jobId
    );


}
