package com.devexpo.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.DTO.jobsDTO;
import com.devexpo.demo.DTO.updatedJobsDTO;
import com.devexpo.demo.entity.SavesJobs;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.entity.jobs;
import com.devexpo.demo.repository.SavedJobsRepo;
import com.devexpo.demo.repository.jobSeekerRepo;
import com.devexpo.demo.repository.jobsRepository;
import com.devexpo.demo.services.jobsServices;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class jobsController {
    @Autowired
    jobsServices jobsServices;

    @Autowired
    jobsRepository jobsRepository;

    @Autowired
    SavedJobsRepo SavedJobsRepo;

    @Autowired
    jobSeekerRepo jobSeekerRepo;

    @PostMapping("/recruiter/postjobs/{recruiterId}")
    public jobs saveJobs(@RequestBody jobs job, @PathVariable Integer recruiterId) {
        return jobsServices.saveJobs(job, recruiterId);
    }

    @PutMapping("/jobs/{id}")
    public jobs updateJob(@PathVariable Integer id, @RequestBody updatedJobsDTO dto) {
        return jobsServices.updateJob(id, dto);
    }

    

    @GetMapping("/jobs/search")
    public List<jobsDTO> searchJobs(@RequestParam(required = false) String keyword,@RequestParam(required = false) String location) {
        System.out.println("Keyword: " + keyword);
        System.out.println("Location: " + location);

        return jobsServices.searchJobs(keyword, location);
    }

    @GetMapping("/jobtitles")
    public List<String> getJobTitles() {
        return jobsServices.getJobTitles();
    }

    @GetMapping("/locations")
    public List<String> getLocations() {
        return jobsServices.getLocations();
    }

    @GetMapping("/jobs/latest")

    public List<jobsDTO> getLatestJobs() {

        List<jobs> jobList = jobsRepository.findTop8ByOrderByPostedDateDesc();

        return jobList.stream().map(job -> {

            jobsDTO dto = new jobsDTO();

            dto.setJob_id(job.getJob_id());

            dto.setJob_title(job.getJob_title());

            dto.setCompany_name(job.getRecruiters().getCompany_name());
 
            if (job.getLocation() != null &&!job.getLocation().isEmpty()) {
 
                dto.setLocation(job.getLocation());

            } 
            else if (job.getDistrict() != null &&job.getState() != null) {

                dto.setLocation(job.getDistrict().getName()+ ", " +job.getState().getName());

            } else {
                 dto.setLocation("Location not available");
            }

            dto.setSalary(job.getSalary());

            return dto;

        }).toList();
    }

    @PostMapping("/savedjobs/save")

    public ResponseEntity<?> saveJob(@RequestParam Integer seekerId, @RequestParam Integer jobId) {

        boolean alreadyExists = SavedJobsRepo.existsBySeeker_SeekerIdAndJob_JobId(seekerId, jobId);

        if (alreadyExists) {

            return ResponseEntity.badRequest().body("Job already saved");
        }

        jobSeekers seeker = jobSeekerRepo.findById(seekerId).orElseThrow();

        jobs job = jobsRepository.findById(jobId).orElseThrow();

        SavesJobs saved = new SavesJobs();

        saved.setSeeker(seeker);
      
        saved.setJob(job);

          return ResponseEntity.ok(SavedJobsRepo.save(saved));
    }

   

}
