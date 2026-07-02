package com.devexpo.demo.DTO;

import java.util.List;

import com.devexpo.demo.entity.Education;
import com.devexpo.demo.entity.Internships;
import com.devexpo.demo.entity.Languages;
import com.devexpo.demo.entity.Projects;

public class jobSeekerFullDTO {
    Integer seekerId; 
    public String phone;
    public String skills;
    public String experience;
    public String profile_summary;
    public String gender;

    public Integer userId;

    public List<Education> educationList;
    public List<Projects> projects;
    public List<Internships> internships;
    public List<Languages> languages;

    public jobSeekerFullDTO() {
    }

    public jobSeekerFullDTO(Integer seekerId,String phone, String skills, String experience, String profile_summary, String gender, Integer userId, List<Education> educationList, List<Projects> projects, List<Internships> internships, List<Languages> languages) {
        this.seekerId=seekerId;
        this.phone = phone;
        this.skills = skills;
        this.experience = experience;
        this.profile_summary = profile_summary;
        this.gender = gender;
        this.userId = userId;
        this.educationList = educationList;
        this.projects = projects;
        this.internships = internships;
        this.languages = languages;
    }

    public Integer getSeekerId() {
    return seekerId;
}

    public void setSeekerId(Integer seekerId) {
    this.seekerId = seekerId;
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

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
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
