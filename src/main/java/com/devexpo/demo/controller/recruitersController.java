package com.devexpo.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.DTO.ApplicationProfileDTO;
import com.devexpo.demo.DTO.jobsDTO;
import com.devexpo.demo.DTO.recruitersDTO;
import com.devexpo.demo.entity.Recruiters;
import com.devexpo.demo.entity.resumes;
import com.devexpo.demo.services.applicationServices;
import com.devexpo.demo.services.jobsServices;
import com.devexpo.demo.services.recruitersServices;

@CrossOrigin(origins="http://localhost:3000")
@RestController
public class recruitersController {
    @Autowired
    recruitersServices recruitersServices;
    @Autowired
    applicationServices applicationServices;
    @Autowired
    jobsServices jobsServices;

    @PostMapping("/recruiter/profile")
    public Recruiters savRecruiters(@RequestBody Recruiters recruiters) {
       return recruitersServices.saveRecruiters(recruiters);
    }

    // @GetMapping("/recruiters/allapplications")
    // public List<ApplicationProfileDTO> getAllApplications() {
    //     return applicationServices.getAllApplications();
    // } 

     @GetMapping("/recruiters/allapplications")
        public List<ApplicationProfileDTO> getAllApplications(
        @RequestParam Integer recruiterId) {

    return applicationServices.getAllApplications(recruiterId);
}
   public List<resumes> getAllResumes() {
    return recruitersServices.getAllResumes();
   }
    
    
     @GetMapping("/recruiter/myjobs/{id}")
    public List<jobsDTO> getAllRecruiterJobs(@PathVariable Integer id) {
         System.out.println("API HIT: recruiterId = " + id);
        return jobsServices.getJobsByRecruiter(id);
    }

   @DeleteMapping("/job/{id}")

public ResponseEntity<String> deleteJobs(@PathVariable Integer id) {

    try {

        System.out.println( "DELETE CALLED : " + id);

        jobsServices.deleteJobs(id);

        return ResponseEntity.ok("Job Deleted Successfully");

    } catch (Exception e) {

        return ResponseEntity.badRequest().body("Unable to delete job");
    }
}

    @PostMapping("/recruiter/update/{userId}")
    public ResponseEntity<Recruiters> updateRecruiter(@PathVariable Integer userId,@RequestBody recruitersDTO dto) {

    Recruiters updatedRecruiter = recruitersServices.updateRecruiter(userId, dto);

    return ResponseEntity.ok(updatedRecruiter);
}
}
