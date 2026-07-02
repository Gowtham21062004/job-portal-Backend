package com.devexpo.demo.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "job_seekers")
public class jobSeekers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("seekerId")
    @Column(name = "seeker_id")
    private Integer seekerId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private users users;

    @Column
    private String phone;

    @Column
    private String skills;

    @Column
    private String experience;

    @Column
    private String education;

    @Column
    private String resume;

    @Column
    private String education_level;

    @Column
    private Integer degree_duration;

    
    @Column(columnDefinition = "TEXT")
    private String profile_summary;

    @Column
    private String gender;

  

    @OneToMany(mappedBy = "jobSeekers", cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
     private List<Education> educationList = new ArrayList<>();

    @OneToMany(mappedBy = "jobSeekers", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference 
    private List<Projects> projects = new ArrayList<>();

    @OneToMany(mappedBy = "jobSeekers", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference 
    private List<Internships> internships = new ArrayList<>();

    @OneToMany(mappedBy = "jobSeekers", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Languages> languages = new ArrayList<>();

    // ================== GETTERS & SETTERS ==================

    public Integer getSeekerId() {
        return seekerId;
    }

    public void setSeekerId(Integer seekerId) {
        this.seekerId = seekerId;
    }

    public users getUsers() {
        return users;
    }

    public void setUsers(users users) {
        this.users = users;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getResume() {
        return resume;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }

    public String getEducation_level() {
        return education_level;
    }

    public void setEducation_level(String education_level) {
        this.education_level = education_level;
    }

    public Integer getDegree_duration() {
        return degree_duration;
    }

    public void setDegree_duration(Integer degree_duration) {
        this.degree_duration = degree_duration;
    }

    public String getProfile_summary() {
        return profile_summary;
    }

    public void setProfile_summary(String profile_summary) {
        this.profile_summary = profile_summary;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<Education> getEducationList() {
        return educationList;
    }

    public void setEducationList(List<Education> educationList) {
        this.educationList = educationList;
    }

    public List<Projects> getProjects() {
        return projects;
    }

    public void setProjects(List<Projects> projects) {
        this.projects = projects;
    }

    public List<Internships> getInternships() {
        return internships;
    }

    public void setInternships(List<Internships> internships) {
        this.internships = internships;
    }

    public List<Languages> getLanguages() {
        return languages;
    }

    public void setLanguages(List<Languages> languages) {
        this.languages = languages;
    }
}