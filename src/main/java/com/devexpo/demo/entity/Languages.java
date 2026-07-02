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
@Table(name = "languages")
public class Languages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "seeker_id")
   @JsonBackReference
    private jobSeekers jobSeekers;

    private String language;
    private String proficiency;

    public Languages() {
    }

    public Languages(Integer id, jobSeekers jobSeekers, String language, String proficiency) {
        this.id = id;
        this.jobSeekers = jobSeekers;
        this.language = language;
        this.proficiency = proficiency;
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

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getProficiency() {
        return proficiency;
    }

    public void setProficiency(String proficiency) {
        this.proficiency = proficiency;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Languages{");
        sb.append("id=").append(id);
        sb.append(", jobSeekers=").append(jobSeekers);
        sb.append(", language=").append(language);
        sb.append(", proficiency=").append(proficiency);
        sb.append('}');
        return sb.toString();
    }
     
    
    
}
