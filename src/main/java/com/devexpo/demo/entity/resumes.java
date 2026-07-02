package com.devexpo.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class resumes {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Integer resume_id;
    @ManyToOne
    @JoinColumn(name="seeker_id")
    jobSeekers jobSeekers;
    @Column
    String resume_file;
    @CreationTimestamp
     @Column(name = "uploaded_date") 
    LocalDateTime uploadedDate;

    public resumes() {
    }

    public resumes(Integer resume_id, jobSeekers jobSeekers, String resume_file, LocalDateTime uploadedDate) {
        this.resume_id = resume_id;
        this.jobSeekers = jobSeekers;
        this.resume_file = resume_file;
        this.uploadedDate = uploadedDate;
    }

    public Integer getResume_id() {
        return resume_id;
    }

    public void setResume_id(Integer resume_id) {
        this.resume_id = resume_id;
    }

    public jobSeekers getJobSeekers() {
        return jobSeekers;
    }

    public void setJobSeekers(jobSeekers jobSeekers) {
        this.jobSeekers = jobSeekers;
    }

    public String getResume_file() {
        return resume_file;
    }

    public void setResume_file(String resume_file) {
        this.resume_file = resume_file;
    }

   public LocalDateTime getUploadedDate() {
    return uploadedDate;
}

public void setUploadedDate(LocalDateTime uploadedDate) {
    this.uploadedDate = uploadedDate;
}

    
    
    
}
