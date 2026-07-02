package com.devexpo.demo.services;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.devexpo.demo.DTO.jobsDTO;
import com.devexpo.demo.DTO.updatedJobsDTO;
import com.devexpo.demo.entity.Recruiters;
import com.devexpo.demo.entity.jobs;
import com.devexpo.demo.repository.SavedJobsRepo;
import com.devexpo.demo.repository.jobsRepository;
import com.devexpo.demo.repository.recruitersRepo;

import jakarta.transaction.Transactional;

@Service
public class jobsServices {

    @Autowired
    jobsRepository jobsRepository;
    
    @Autowired
    recruitersRepo recruitersRepo;
     
    @Autowired
    SavedJobsRepo savedJobsRepo;


    public jobs saveJobs(jobs job, Integer recruiterId) {

    Recruiters recruiter = recruitersRepo.findById(recruiterId)
            .orElseThrow(() -> new RuntimeException("Recruiter not found"));

    job.setRecruiters(recruiter);  
    return jobsRepository.save(job);
}

    // public List<jobs> getAllJobs() {
    //     return jobsRepository.findAll();
    // }

   public jobs updateJob(Integer id, updatedJobsDTO dto) {

    Optional<jobs> optionalJob = jobsRepository.findById(id);

    if(optionalJob.isPresent()) { 
        jobs existingJob = optionalJob.get();

        existingJob.setJob_title(dto.getJob_title());
        existingJob.setJob_description(dto.getJob_description());
        existingJob.setLocation(dto.getLocation());
        existingJob.setSalary(dto.getSalary());
        existingJob.setSkillsrequired(dto.getSkills_required());

        return jobsRepository.save(existingJob);
    } else {
        throw new RuntimeException("Job not found");
    }
}


@Transactional

public String deleteJobs(Integer id) {

    // DELETE SAVED JOBS FIRST

    savedJobsRepo.deleteByJobId(id);

    // DELETE JOB

    jobsRepository.deleteById(id);

    return "Job Deleted";
}

// public List<jobs> getJobsByRecruiters(Integer recruiterId) {
//     return jobsRepository.findJobsByRecruiter(recruiterId);
// }

public List<jobsDTO> getJobsByRecruiter(Integer recruiterID) {

    List<jobs> jobList = jobsRepository.findJobsByRecruiter(recruiterID);

    return jobList.stream().map(job -> new jobsDTO(
            job.getJob_id(),
            job.getJob_title(),
            job.getRecruiters().getCompany_name(),
            job.getDistrict() != null ? job.getDistrict().getName() : null,
            job.getState() != null ? job.getState().getName() : null,
            job.getJob_description(),
            job.getSalary(),
            job.getSkillsrequired(),
            job.getPosted_date(),
            job.getLocation()
    )).toList();
}
   

    public List<jobsDTO> searchJobs(String keyword, String location) {

    List<jobs> jobList = jobsRepository.searchJobs(keyword, location);

    return jobList.stream().map(job -> {
        jobsDTO dto = new jobsDTO();

        dto.setJob_id(job.getJob_id());
        dto.setJob_title(job.getJob_title());
        dto.setCompany_name(job.getRecruiters().getCompany_name());
        if (job.getLocation() != null && !job.getLocation().isEmpty()) {
            dto.setLocation(job.getLocation());
        } else if (job.getDistrict() != null && job.getState() != null) {
            dto.setLocation(
                job.getDistrict().getName() + ", " +
                job.getState().getName()
            );
        } else {
            dto.setLocation("Location not available");
        }

        dto.setSalary(job.getSalary());
        dto.setRequired_skills(job.getSkillsrequired());

        return dto;
    }).toList();
}

  public List<String> getJobTitles() {
    return jobsRepository.findDistinctJobTitles();
  }

   public List<String> getLocations() {
    return jobsRepository.findDistinctDistricts();
   }

    public List<jobsDTO> getJobs(int page, int size) {

    Pageable pageable = PageRequest.of(page,size,Sort.by("posted_date").descending());

    Page<jobs> jobPage = jobsRepository.findAll(pageable);

     return jobPage.getContent().stream().map(job -> {
        jobsDTO dto = new jobsDTO();

        dto.setJob_id(job.getJob_id());
        dto.setJob_title(job.getJob_title());
        dto.setCompany_name(job.getRecruiters().getCompany_name());

        if (job.getLocation() != null && !job.getLocation().isEmpty()) {
            dto.setLocation(job.getLocation());
        } else if (job.getDistrict() != null && job.getState() != null) {
            dto.setLocation(
                job.getDistrict().getName() + ", " +
                job.getState().getName()
            );
        } 
        else {
            dto.setLocation("Location not available");
        }

        dto.setSalary(job.getSalary());

        return dto;
    }).toList();
}
}

    