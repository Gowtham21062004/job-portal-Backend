package com.devexpo.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name="saved_jobss")
@Entity
public class SavedJobs {

    @Id
    @GeneratedValue(
        strategy =
        GenerationType.IDENTITY
    )
    private Integer id;

    @ManyToOne
    @JoinColumn(
        name = "job_id"
    )
    @JsonIgnoreProperties({
    "savedJobs"
})
    private jobs jobs;

    @ManyToOne
    @JoinColumn(
        name = "job_seeker_id"
    )
    private jobSeekers jobSeekers;

    public SavedJobs() {
    }

    public SavedJobs(Integer id, jobs jobs, jobSeekers jobSeekers) {
        this.id = id;
        this.jobs = jobs;
        this.jobSeekers = jobSeekers;
    }

   
    

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public jobs getJobs() {
        return jobs;
    }

    public void setJobs(jobs jobs) {
        this.jobs = jobs;
    }

    public jobSeekers getJobSeekers() {
        return jobSeekers;
    }

    public void setJobSeekers(
            jobSeekers jobSeekers
    ) {
        this.jobSeekers =
                jobSeekers;
    }
}