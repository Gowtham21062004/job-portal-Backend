package com.devexpo.demo.DTO;

import java.time.LocalDateTime;

public class jobsDTO {
    Integer job_id;
    String job_title;
    String company_name;
      String state;
     String district;
    String job_description;
    String salary;
    String required_skills;
    LocalDateTime posted_date;
    String location;

    public jobsDTO() {
    }

    public jobsDTO(Integer job_id, String job_title, String company_name, String state, String district, String job_description, String salary, String required_skills, LocalDateTime posted_date, String location) {
        this.job_id = job_id;
        this.job_title = job_title;
        this.company_name = company_name;
        this.state = state;
        this.district = district;
        this.job_description = job_description;
        this.salary = salary;
        this.required_skills = required_skills;
        this.posted_date = posted_date;
        this.location = location;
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

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getJob_description() {
        return job_description;
    }

    public void setJob_description(String job_description) {
        this.job_description = job_description;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getRequired_skills() {
        return required_skills;
    }

    public void setRequired_skills(String required_skills) {
        this.required_skills = required_skills;
    }

    public LocalDateTime getPosted_date() {
        return posted_date;
    }

    public void setPosted_date(LocalDateTime posted_date) {
        this.posted_date = posted_date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

   
    
}
