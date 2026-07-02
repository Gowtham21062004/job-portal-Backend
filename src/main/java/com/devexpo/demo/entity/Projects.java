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
@Table(name = "projects")
public class Projects {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "seeker_id")
    @JsonBackReference
    private jobSeekers jobSeekers;

    private String title;
    private String description;

    public Projects() {
    }

    public Projects(Integer id, jobSeekers jobSeekers, String title, String description) {
        this.id = id;
        this.jobSeekers = jobSeekers;
        this.title = title;
        this.description = description;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Projects{");
        sb.append("id=").append(id);
        sb.append(", jobSeekers=").append(jobSeekers);
        sb.append(", title=").append(title);
        sb.append(", description=").append(description);
        sb.append('}');
        return sb.toString();
    }

    
}