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
@Table(name = "education_details")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Integer id;

    @ManyToOne
    @JoinColumn(name = "seeker_id")
   

    @JsonBackReference
     jobSeekers jobSeekers;

     String level; 
     String course;
     String institution;
     Integer passed_year;
     Double percentage; 

    public Education() {
    }

    public Education(Integer id, jobSeekers jobSeekers, String level, String course, String institution, Integer passed_year, Double percentage) {
        this.id = id;
        this.jobSeekers = jobSeekers;
        this.level = level;
        this.course = course;
        this.institution = institution;
        this.passed_year = passed_year;
        this.percentage = percentage;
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

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public Integer getPassed_year() {
        return passed_year;
    }

    public void setPassed_year(Integer passed_year) {
        this.passed_year = passed_year;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    
}