package com.devexpo.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "job_details")
public class jobDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_details_id")
    private Integer jobDetailsId;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private jobs job;

    @ManyToOne
    @JoinColumn(name = "recruiter_id")
    private Recruiters recruiter;

    @Column(name = "job_title")
    private String jobTitle;

    @Column(name = "location")
    private String location;

    @Column(name = "salary")
    private String salary;

    @Column(name = "company_website")
    private String companyWebsite;

    @Column(name = "experience")
    private String experience;

    @Column(name = "full_job_description", columnDefinition = "TEXT")
    private String fullJobDescription;

    @Column(name = "company_about", columnDefinition = "TEXT")
    private String companyAbout;

    @Column(name = "role_overview", columnDefinition = "TEXT")
    private String roleOverview;

    @Column(name = "key_responsibilities", columnDefinition = "TEXT")
    private String keyResponsibilities;

    @Column(name = "required_skills", columnDefinition = "TEXT")
    private String requiredSkills;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    

    public jobDetails() {
    }

    public jobDetails(Integer jobDetailsId, jobs job, Recruiters recruiter, String jobTitle, String location, String salary, String companyWebsite, String experience, String fullJobDescription, String companyAbout, String roleOverview, String keyResponsibilities, String requiredSkills, LocalDateTime createdAt) {
        this.jobDetailsId = jobDetailsId;
        this.job = job;
        this.recruiter = recruiter;
        this.jobTitle = jobTitle;
        this.location = location;
        this.salary = salary;
        this.companyWebsite = companyWebsite;
        this.experience = experience;
        this.fullJobDescription = fullJobDescription;
        this.companyAbout = companyAbout;
        this.roleOverview = roleOverview;
        this.keyResponsibilities = keyResponsibilities;
        this.requiredSkills = requiredSkills;
        this.createdAt = createdAt;
    }

    public Integer getJobDetailsId() {
        return jobDetailsId;
    }

    public void setJobDetailsId(Integer jobDetailsId) {
        this.jobDetailsId = jobDetailsId;
    }

    public jobs getJob() {
        return job;
    }

    public void setJob(jobs job) {
        this.job = job;
    }

    public Recruiters getRecruiter() {
        return recruiter;
    }

    public void setRecruiter(Recruiters recruiter) {
        this.recruiter = recruiter;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String companyWebsite) {
        this.companyWebsite = companyWebsite;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getFullJobDescription() {
        return fullJobDescription;
    }

    public void setFullJobDescription(String fullJobDescription) {
        this.fullJobDescription = fullJobDescription;
    }

    public String getCompanyAbout() {
        return companyAbout;
    }

    public void setCompanyAbout(String companyAbout) {
        this.companyAbout = companyAbout;
    }

    public String getRoleOverview() {
        return roleOverview;
    }

    public void setRoleOverview(String roleOverview) {
        this.roleOverview = roleOverview;
    }

    public String getKeyResponsibilities() {
        return keyResponsibilities;
    }

    public void setKeyResponsibilities(String keyResponsibilities) {
        this.keyResponsibilities = keyResponsibilities;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

   
    

}