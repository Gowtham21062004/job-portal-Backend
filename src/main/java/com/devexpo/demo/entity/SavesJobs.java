package com.devexpo.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class SavesJobs {
  @Id
    @GeneratedValue(strategy =
        GenerationType.IDENTITY)

    Integer id;

    @ManyToOne
    @JoinColumn(name = "seeker_id")
    jobSeekers seeker;

    @ManyToOne
    @JoinColumn(name = "job_id")
    jobs job;

    public SavesJobs() {
    }

    public SavesJobs(Integer id, jobSeekers seeker, jobs job) {
        this.id = id;
        this.seeker = seeker;
        this.job = job;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public jobSeekers getSeeker() {
        return seeker;
    }

    public void setSeeker(jobSeekers seeker) {
        this.seeker = seeker;
    }

    public jobs getJob() {
        return job;
    }

    public void setJob(jobs job) {
        this.job = job;
    }

   
}
