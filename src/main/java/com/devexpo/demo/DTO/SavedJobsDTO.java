package com.devexpo.demo.DTO;

public class SavedJobsDTO {
   Integer id;
   Integer job_id;
   String job_title;
   String company_name;
   String location;
   String salary;

   
    public SavedJobsDTO() {
    }

    public SavedJobsDTO(Integer id, Integer job_id, String job_title, String company_name, String location, String salary) {
        this.id = id;
        this.job_id = job_id;
        this.job_title = job_title;
        this.company_name = company_name;
        this.location = location;
        this.salary = salary;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

   
} 
