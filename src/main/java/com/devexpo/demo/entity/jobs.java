package com.devexpo.demo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

    @Entity
    @Table(name="jobs")
    public class jobs {
        
        @Id
        
        @GeneratedValue(strategy=GenerationType.IDENTITY)
        @Column(name="job_id")
        Integer jobId;
        @ManyToOne
        @JoinColumn(name="recruiter_id")
        Recruiters recruiters;
        @Column(name="job_title")
        String jobTitle;
        @Column
        String job_description;
        @Column
        String location;
    @ManyToOne
    @JoinColumn(name = "country_id")
        country country;
        @ManyToOne
        @JoinColumn(name = "state_id")
        state state;
        @ManyToOne
        @JoinColumn(name = "district_id")
        district district;
        @Column
        String salary;
        @Column(name="skills_required")
        String skillsrequired;
        @CreationTimestamp
        @Column(name="posted_date")
        LocalDateTime postedDate;
        @CreationTimestamp
        LocalDate application_deadline;

        public jobs() {
        }

    public jobs(Integer jobId, Recruiters recruiters, String jobTitle, String job_description, String location, String salary, String skillsrequired, LocalDateTime postedDate, LocalDate application_deadline,country country,state state,district district) {
        this.jobId = jobId;
        this.recruiters = recruiters;
        this.jobTitle = jobTitle;
        this.job_description = job_description;
        this.location = location;
        this.salary = salary;
        this.skillsrequired = skillsrequired;
        this.postedDate = postedDate;
        this.application_deadline = application_deadline;
        this.country=country;
        this.state=state;
        this.district=district;
    }
   @JsonProperty("job_id")
    public Integer getJob_id() {
        return jobId;
    }

    public void setJob_id(Integer jobId) {
        this.jobId = jobId;
    }

    public Recruiters getRecruiters() {
        return recruiters;
    }

    public void setRecruiters(Recruiters recruiters) {
        this.recruiters = recruiters;
    }

    public String getJob_title() {
        return jobTitle;
    }

    public void setJob_title(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJob_description() {
        return job_description;
    }

    public void setJob_description(String job_description) {
        this.job_description = job_description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public country getCountry() {
        return country;
    }

    public void setCountry(country country) {
        this.country = country;
    }

    public state getState() {
        return state;
    }

    public void setState(state state) {
        this.state = state;
    }

    public district getDistrict() {
        return district;
    }

    public void setDistrict(district district) {
        this.district = district;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getSkillsrequired() {
        return skillsrequired;
    }

    public void setSkillsrequired(String skillsrequired) {
        this.skillsrequired = skillsrequired;
    }

    public LocalDateTime getPosted_date() {
        return postedDate;
    }

    public void setPosted_date(LocalDateTime postedDate) {
        this.postedDate = postedDate;
    }

    public LocalDate getApplication_deadline() {
        return application_deadline;
    }

    public void setApplication_deadline(LocalDate application_deadline) {
        this.application_deadline = application_deadline;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 53 * hash + Objects.hashCode(this.jobId);
        hash = 53 * hash + Objects.hashCode(this.recruiters);
        hash = 53 * hash + Objects.hashCode(this.jobTitle);
        hash = 53 * hash + Objects.hashCode(this.job_description);
        hash = 53 * hash + Objects.hashCode(this.location);
        hash = 53 * hash + Objects.hashCode(this.country);
        hash = 53 * hash + Objects.hashCode(this.state);
        hash = 53 * hash + Objects.hashCode(this.district);
        hash = 53 * hash + Objects.hashCode(this.salary);
        hash = 53 * hash + Objects.hashCode(this.skillsrequired);
        hash = 53 * hash + Objects.hashCode(this.postedDate);
        hash = 53 * hash + Objects.hashCode(this.application_deadline);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final jobs other = (jobs) obj;
        if (!Objects.equals(this.jobTitle, other.jobTitle)) {
            return false;
        }
        if (!Objects.equals(this.job_description, other.job_description)) {
            return false;
        }
        if (!Objects.equals(this.location, other.location)) {
            return false;
        }
        if (!Objects.equals(this.country, other.country)) {
            return false;
        }
        if (!Objects.equals(this.state, other.state)) {
            return false;
        }
        if (!Objects.equals(this.district, other.district)) {
            return false;
        }
        if (!Objects.equals(this.salary, other.salary)) {
            return false;
        }
        if (!Objects.equals(this.skillsrequired, other.skillsrequired)) {
            return false;
        }
        if (!Objects.equals(this.jobId, other.jobId)) {
            return false;
        }
        if (!Objects.equals(this.recruiters, other.recruiters)) {
            return false;
        }
        if (!Objects.equals(this.postedDate, other.postedDate)) {
            return false;
        }
        return Objects.equals(this.application_deadline, other.application_deadline);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("jobs{");
        sb.append("job_id=").append(jobId);
        sb.append(", recruiters=").append(recruiters);
        sb.append(", job_title=").append(jobTitle);
        sb.append(", job_description=").append(job_description);
        sb.append(", location=").append(location);
        sb.append(", country=").append(country);
        sb.append(", state=").append(state);
        sb.append(", district=").append(district);
        sb.append(", salary=").append(salary);
        sb.append(", skillsrequired=").append(skillsrequired);
        sb.append(", posted_date=").append(postedDate);
        sb.append(", application_deadline=").append(application_deadline);
        sb.append('}');
        return sb.toString();
    }
   
     
   
    
    
}
