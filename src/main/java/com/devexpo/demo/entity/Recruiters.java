package com.devexpo.demo.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="recruiters")
public class Recruiters {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="recruiter_id")
   Integer recruiterId;
   @ManyToOne
   @JoinColumn(name="user_id")
   users users;
   @Column
   String company_name;
   @Column
   String company_location;
   @Column
   String company_website;
   @Column
   String contant_person_name;
   @Column
   String contact_email;
   @Column
   String contact_phone;

    public Recruiters() {
    }

    public Recruiters(Integer recruiterId, users users, String company_name, String company_location, String company_website, String contant_person_name, String contact_email, String contact_phone) {
        this.recruiterId = recruiterId;
        this.users = users;
        this.company_name = company_name;
        this.company_location = company_location;
        this.company_website = company_website;
        this.contant_person_name = contant_person_name;
        this.contact_email = contact_email;
        this.contact_phone = contact_phone;
    }

    public Integer getRecruiter_id() {
        return recruiterId;
    }

    public void setRecruiter_id(Integer recruiterId) {
        this.recruiterId = recruiterId;
    }

    public users getUsers() {
        return users;
    }

    public void setUsers(users users) {
        this.users = users;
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

    public String getContant_person_name() {
        return contant_person_name;
    }

    public void setContant_person_name(String contant_person_name) {
        this.contant_person_name = contant_person_name;
    }

    public String getContact_email() {
        return contact_email;
    }

    public void setContact_email(String contact_email) {
        this.contact_email = contact_email;
    }

    public String getContact_phone() {
        return contact_phone;
    }

    public void setContact_phone(String contact_phone) {
        this.contact_phone = contact_phone;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 53 * hash + Objects.hashCode(this.recruiterId);
        hash = 53 * hash + Objects.hashCode(this.users);
        hash = 53 * hash + Objects.hashCode(this.company_name);
        hash = 53 * hash + Objects.hashCode(this.company_location);
        hash = 53 * hash + Objects.hashCode(this.company_website);
        hash = 53 * hash + Objects.hashCode(this.contant_person_name);
        hash = 53 * hash + Objects.hashCode(this.contact_email);
        hash = 53 * hash + Objects.hashCode(this.contact_phone);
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
        final Recruiters other = (Recruiters) obj;
        if (!Objects.equals(this.company_name, other.company_name)) {
            return false;
        }
        if (!Objects.equals(this.company_location, other.company_location)) {
            return false;
        }
        if (!Objects.equals(this.company_website, other.company_website)) {
            return false;
        }
        if (!Objects.equals(this.contant_person_name, other.contant_person_name)) {
            return false;
        }
        if (!Objects.equals(this.contact_email, other.contact_email)) {
            return false;
        }
        if (!Objects.equals(this.contact_phone, other.contact_phone)) {
            return false;
        }
        if (!Objects.equals(this.recruiterId, other.recruiterId)) {
            return false;
        }
        return Objects.equals(this.users, other.users);
    }

    @Override
    public String toString() {
        return "Recruiters [recruiter_id=" + recruiterId + ", users=" + users + ", company_name=" + company_name
                + ", company_location=" + company_location + ", company_website=" + company_website
                + ", contant_person_name=" + contant_person_name + ", contact_email=" + contact_email
                + ", contact_phone=" + contact_phone + ", getRecruiter_id()=" + getRecruiter_id() + ", getUsers()="
                + getUsers() + ", getCompany_name()=" + getCompany_name() + ", getCompany_location()="
                + getCompany_location() + ", getCompany_website()=" + getCompany_website()
                + ", getContant_person_name()=" + getContant_person_name() + ", getClass()=" + getClass()
                + ", getContact_email()=" + getContact_email() + ", getContact_phone()=" + getContact_phone()
                + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }

   

    

    
}
