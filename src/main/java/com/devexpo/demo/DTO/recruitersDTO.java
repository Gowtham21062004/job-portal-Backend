package com.devexpo.demo.DTO;

import java.time.LocalDateTime;

public class recruitersDTO {
  Integer recruiter_id;
  String recruiter_name;
  String recruiter_email;
  String company_name;
  String company_location;
  String company_website;
  String district;
  LocalDateTime created_at;

    public recruitersDTO() {
    }

    public recruitersDTO(Integer recruiter_id, String recruiter_name, String recruiter_email, String company_name, String company_location, String company_website, LocalDateTime created_at,String district) {
        this.recruiter_id = recruiter_id;
        this.recruiter_name = recruiter_name;
        this.recruiter_email = recruiter_email;
        this.company_name = company_name;
        this.company_location = company_location;
        this.company_website = company_website;
        this.created_at = created_at;
        this.district=district;
    }

    public Integer getRecruiter_id() {
        return recruiter_id;
    }

    public void setRecruiter_id(Integer recruiter_id) {
        this.recruiter_id = recruiter_id;
    }

    public String getRecruiter_name() {
        return recruiter_name;
    }

    public void setRecruiter_name(String recruiter_name) {
        this.recruiter_name = recruiter_name;
    }

    public String getRecruiter_email() {
        return recruiter_email;
    }

    public void setRecruiter_email(String recruiter_email) {
        this.recruiter_email = recruiter_email;
    }

    public String getCompany_name() {
        return company_name;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    public String getCompany_location() {
        return company_location;
    }

    public void setCompany_location(String company_location) {
        this.company_location = company_location;
    }

    public String getCompany_website() {
        return company_website;
    }

    public void setCompany_website(String company_website) {
        this.company_website = company_website;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public String getDistrict() {
        return district;

    }

    public void setDistrict(String district) {
        this.district=district;
    }

    
}
