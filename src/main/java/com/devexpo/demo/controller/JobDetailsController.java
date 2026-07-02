package com.devexpo.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.entity.jobDetails;
import com.devexpo.demo.services.JobDetailsServices;

@RestController
@CrossOrigin(origins = "https://localhost:3000") 
@RequestMapping("/jobdetails")
public class JobDetailsController {

    @Autowired
    private JobDetailsServices jobDetailsServices;

    
    @GetMapping("/job/{jobId}")
    public jobDetails getJobDetails(@PathVariable Integer jobId) {
        return jobDetailsServices.getJobDetailsByJobId(jobId);
    }

   
    @PostMapping
    public jobDetails saveJobDetails(@RequestBody jobDetails jobDetails) {
        return jobDetailsServices.saveJobDetails(jobDetails);
    }

    
    @PutMapping("/{id}")
    public jobDetails updateJobDetails(
            @PathVariable Integer id,
            @RequestBody jobDetails jobDetails) {

        return jobDetailsServices.updateJobDetails(id, jobDetails);
    }

  
    @DeleteMapping("/{id}")
    public String deleteJobDetails(@PathVariable Integer id) {

        jobDetailsServices.deleteJobDetails(id);
        return "Deleted successfully";
    }
}