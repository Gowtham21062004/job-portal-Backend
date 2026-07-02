package com.devexpo.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.DTO.SavedJobsDTO;
import com.devexpo.demo.DTO.appliedJobsDTO;
import com.devexpo.demo.DTO.jobSeekerFullDTO;
import com.devexpo.demo.DTO.jobsDTO;
import com.devexpo.demo.entity.SavedJobs;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.services.jobSeekersServices;

@RestController
public class jobSeekerController {
    @Autowired
   jobSeekersServices jobSeekersServices;

    
  //  @PostMapping("/jobseekers")
  //  public jobSeekers savJobSeekers(@RequestBody jobSeekers jobSeekers) {
  //   return jobSeekersServices.savSeekers(jobSeekers);
  //  }

 @PostMapping("/jobseekers")
public ResponseEntity<?> saveFullProfile(@RequestBody jobSeekerFullDTO dto) {

    jobSeekers saved = jobSeekersServices.saveFullProfile(dto);

    Map<String, Object> response = new HashMap<>();
    response.put("seekerId", saved.getSeekerId());

    return ResponseEntity.ok(response);
}

  @GetMapping("/jobseekers/alljobs")
  public List<jobsDTO> getAllJobs() {
    return jobSeekersServices.getAllJobs();
      }

   @GetMapping("/jobseekers/filters")
   public List<jobsDTO> filterJobs(@RequestParam String location,@RequestParam String skills_required) {
      return jobSeekersServices.filterJobs(location, skills_required);
    }

    @PutMapping("/jobseekers/{id}")
   public ResponseEntity<?> updateProfile(
        @PathVariable Integer id,
        @RequestBody jobSeekerFullDTO dto) {

    jobSeekers updated = jobSeekersServices.updateProfile(id, dto);

    Map<String, Object> response = new HashMap<>();
    response.put("seekerId", updated.getSeekerId());

    return ResponseEntity.ok(response);
}

  @GetMapping("{id}/appliedjobs")
  public List<appliedJobsDTO> appliedJobs(@PathVariable Integer id) {
    return jobSeekersServices.getAllAppliedJobs(id);
  }
   
  @PostMapping("/save-job")

public SavedJobs saveJob(

@RequestParam Integer jobId,

@RequestParam Integer seekerId

) {

    return jobSeekersServices
            .saveJob(
                    jobId,
                    seekerId
            );
}
 
@GetMapping("/saved-jobs/{id}")

public List<SavedJobsDTO>
getSavedJobs(

@PathVariable Integer id

) {

    return jobSeekersServices
            .getSavedJobs(id);
}

@GetMapping("/savedjobs/count/{id}")

public Long getSavedJobsCount(

@PathVariable Integer id

) {

    return jobSeekersServices
            .getSavedJobsCount(id);
}
}
