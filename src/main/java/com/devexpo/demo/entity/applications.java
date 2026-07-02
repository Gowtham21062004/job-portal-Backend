package com.devexpo.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

    @Entity
    public class applications {

        @Id
        @GeneratedValue(strategy=GenerationType.IDENTITY)
        Integer application_id;

        @ManyToOne
        @JoinColumn(name="job_id")
        jobs job;

        @ManyToOne
        @JoinColumn(name="seeker_id")
        jobSeekers jobSeekers;

        @ManyToOne(fetch=FetchType.EAGER)
        @JoinColumn(name = "resume_id")
        resumes resume;

        @Column
        String status;

    @CreationTimestamp
    LocalDateTime applied_date;

    public applications() {}

    public applications(Integer application_id, jobs job, jobSeekers jobSeekers, resumes resume, String status, LocalDateTime applied_date) {
        this.application_id = application_id;
        this.job = job;
        this.jobSeekers = jobSeekers;
        this.resume = resume;
        this.status = status;
        this.applied_date = applied_date;
    }

    public Integer getApplication_id() {
        return application_id;
    }

    public void setApplication_id(Integer application_id) {
        this.application_id = application_id;
    }

    public jobs getJob() {
        return job;
    }

    public void setJob(jobs job) {
        this.job = job;
    }

    public jobSeekers getJobSeekers() {
        return jobSeekers;
    }

    public void setJobSeekers(jobSeekers jobSeekers) {
        this.jobSeekers = jobSeekers;
    }

    public resumes getResume() {
        return resume;
    }

    public void setResume(resumes resume) {
        this.resume = resume;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getApplied_date() {
        return applied_date;
    }

    public void setApplied_date(LocalDateTime applied_date) {
        this.applied_date = applied_date;
    }
     
}