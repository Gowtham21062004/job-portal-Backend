package com.devexpo.demo.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.devexpo.demo.entity.Education;
import com.devexpo.demo.entity.Internships;
import com.devexpo.demo.entity.Languages;
import com.devexpo.demo.entity.Projects;

public class ApplicationProfileDTO {
   
    Integer applicationId;

   
     String jobTitle;
     String companyName;
     String location;

   
     String name;
     String email;
     String phone;
     String skills;
     String experience;
      
     String summary;
     String gender;

     List<Education> educationList;
     List<Projects> projectList;
     List<Internships> internships;
     List<Languages> languageList;
     
    
     String status;
     LocalDateTime appliedDate;

   
     String resumeUrl;

    public ApplicationProfileDTO() {
    }

    public ApplicationProfileDTO(Integer applicationId, String jobTitle, String companyName, String location, String name, String email, String phone, String skills, String experience, String summary, String gender, List<Education> educationList, List<Projects> projectList, List<Internships> internships, List<Languages> languageList, String status, LocalDateTime appliedDate, String resumeUrl) {
        this.applicationId = applicationId;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.location = location;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.skills = skills;
        this.experience = experience;
        this.summary = summary;
        this.gender = gender;
        this.educationList = educationList;
        this.projectList = projectList;
        this.internships = internships;
        this.languageList = languageList;
        this.status = status;
        this.appliedDate = appliedDate;
        this.resumeUrl = resumeUrl;
    }

    public Integer getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Integer applicationId) {
        this.applicationId = applicationId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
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

    public List<Projects> getProjectList() {
        return projectList;
    }

    public void setProjectList(List<Projects> projectList) {
        this.projectList = projectList;
    }

    public List<Internships> getInternships() {
        return internships;
    }

    public void setInternships(List<Internships> internships) {
        this.internships = internships;
    }

    public List<Languages> getLanguageList() {
        return languageList;
    }

    public void setLanguageList(List<Languages> languageList) {
        this.languageList = languageList;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDateTime appliedDate) {
        this.appliedDate = appliedDate;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    

}