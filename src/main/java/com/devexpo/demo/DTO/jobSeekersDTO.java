package com.devexpo.demo.DTO;

public class jobSeekersDTO {
   Integer jobSeeker_id;
   String name;
   String email;
   String phone;
   String skills;
   String experience;
   String education;
   String resume;
   String education_level;
   Integer degree_duration;

    public jobSeekersDTO() {
    }

    public jobSeekersDTO(Integer jobSeeker_id, String name, String email, String phone, String skills, String experience, String education, String resume, String education_level, Integer degree_duration) {
        this.jobSeeker_id = jobSeeker_id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.skills = skills;
        this.experience = experience;
        this.education = education;
        this.resume = resume;
        this.education_level = education_level;
        this.degree_duration=degree_duration;
    }

    public Integer getJobSeeker_id() {
        return jobSeeker_id;
    }

    public void setJobSeeker_id(Integer jobSeeker_id) {
        this.jobSeeker_id = jobSeeker_id;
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
}
