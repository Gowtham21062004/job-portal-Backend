package com.devexpo.demo.entity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "internships")
public class Internships {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Integer id;

    @ManyToOne
    @JoinColumn(name = "seeker_id")
    @JsonBackReference
     jobSeekers jobSeekers;

     String company;
     String role;
     String duration;

    public Internships() {
    }

    public Internships(Integer id, jobSeekers jobSeekers, String company, String role, String duration) {
        this.id = id;
        this.jobSeekers = jobSeekers;
        this.company = company;
        this.role = role;
        this.duration = duration;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    @JsonIgnore
    public jobSeekers getSeeker() {
        return jobSeekers;
    }

    public void setSeeker(jobSeekers jobSeekers) {
        this.jobSeekers = jobSeekers;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    
}