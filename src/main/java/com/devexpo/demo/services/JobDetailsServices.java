package com.devexpo.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devexpo.demo.entity.jobDetails;
import com.devexpo.demo.repository.JobDetailsRepo;

@Service
public class JobDetailsServices {
   
    @Autowired
    private JobDetailsRepo jobDetailsRepo;
    public jobDetails getJobDetailsByJobId(Integer jobId) {

        return jobDetailsRepo
                .findByJob_JobId(jobId)
                .orElseThrow(() -> new RuntimeException("Job details not found for jobId: " + jobId));
    }

    public jobDetails getById(Integer jobDetailsId) {

        return jobDetailsRepo.findById(jobDetailsId)
                    .orElseThrow(() -> new RuntimeException("JobDetails not found"));
        }

    public jobDetails saveJobDetails(jobDetails jobDetails) {

        boolean exists = jobDetailsRepo.existsByJob_JobId(
                jobDetails.getJob().getJob_id()
        );

        if (exists) {
            throw new RuntimeException("Job details already exist for this job");
        }

        return jobDetailsRepo.save(jobDetails);
    }

    public jobDetails updateJobDetails(Integer jobDetailsId, jobDetails updatedData) {

        jobDetails existing = jobDetailsRepo.findById(jobDetailsId)
                .orElseThrow(() -> new RuntimeException("JobDetails not found"));

       
        existing.setJobTitle(updatedData.getJobTitle());
        existing.setLocation(updatedData.getLocation());
        existing.setSalary(updatedData.getSalary());
        existing.setExperience(updatedData.getExperience());
        existing.setCompanyWebsite(updatedData.getCompanyWebsite());
        existing.setFullJobDescription(updatedData.getFullJobDescription());
        existing.setCompanyAbout(updatedData.getCompanyAbout());
        existing.setRoleOverview(updatedData.getRoleOverview());
        existing.setKeyResponsibilities(updatedData.getKeyResponsibilities());
        existing.setRequiredSkills(updatedData.getRequiredSkills());

        return jobDetailsRepo.save(existing);
    }

    //  DELETE Function 

    public void deleteJobDetails(Integer jobDetailsId) {

        if (!jobDetailsRepo.existsById(jobDetailsId)) {
            throw new RuntimeException("JobDetails not found");
        }

        jobDetailsRepo.deleteById(jobDetailsId);
    }
}
