package com.devexpo.demo.DTO;

import java.time.LocalDateTime;


public class appliedJobsDTO {
   private Integer job_id;
    private String job_title;
    private String company_name;
    private String location;
    private String status;
    private LocalDateTime applied_date;
    String resumeUrl;

    public appliedJobsDTO() {
    }

    public appliedJobsDTO(Integer job_id, String job_title, String company_name, String location, String status, LocalDateTime applied_date, String resumeUrl) {
        this.job_id = job_id;
        this.job_title = job_title;
        this.company_name = company_name;
        this.location = location;
        this.status = status;
        this.applied_date = applied_date;
        this.resumeUrl = resumeUrl;
    }

    public Integer getJob_id() {
        return job_id;
    }

    public void setJob_id(Integer job_id) {
        this.job_id = job_id;
    }

    public String getJob_title() {
        return job_title;
    }

    public void setJob_title(String job_title) {
        this.job_title = job_title;
    }

    public String getCompany_name() {
        return company_name;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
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

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    
    

     
}
