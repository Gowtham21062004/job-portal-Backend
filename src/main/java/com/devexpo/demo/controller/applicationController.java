package com.devexpo.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.DTO.ApplicationRequestDTO;
import com.devexpo.demo.DTO.appliedJobsDTO;
import com.devexpo.demo.entity.applications;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.repository.applicationRepository;
import com.devexpo.demo.repository.jobSeekerRepo;
import com.devexpo.demo.services.applicationServices;

@RestController
public class applicationController {
    @Autowired
    applicationServices applicationServices;
    
    @Autowired
    jobSeekerRepo jobSeekerRepo;
     
    @Autowired
    applicationRepository applicationRepository;

   @PostMapping("/applications")
    public applications saveApplications(@RequestBody ApplicationRequestDTO dto) {
        System.out.println("API HIT ✅");
    return applicationServices.saveApplications(dto);
    }


    @GetMapping("/jobseeker/{userId}")
    public jobSeekers getSeekerByUserId(@PathVariable Integer userId) {

    List<jobSeekers> list = jobSeekerRepo.findByUsersUserId(userId);

    if (list.isEmpty()) {
        throw new RuntimeException("Seeker not found");
    }

    jobSeekers seeker = list.get(0);

    System.out.println("SeekerId from backend: " + seeker.getSeekerId()); 

    return seeker;
}
       
    @GetMapping("/jobseekers/{seekerId}/appliedjobs")
    public List<appliedJobsDTO> getAppliedJobs(@PathVariable Integer seekerId) {
    return applicationServices.getAppliedJobs(seekerId);
     }    


      @PutMapping("/applications/{id}/status")
      public ResponseEntity<?> updateStatus(@PathVariable Integer id,@RequestParam String status) {

      applications app = applicationRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));

      app.setStatus(status);   

      applicationRepository.save(app); 

     return ResponseEntity.ok("Updated");
   }
}
