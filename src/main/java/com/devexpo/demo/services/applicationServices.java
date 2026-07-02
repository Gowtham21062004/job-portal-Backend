package com.devexpo.demo.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devexpo.demo.DTO.ApplicationProfileDTO;
import com.devexpo.demo.DTO.ApplicationRequestDTO;
import com.devexpo.demo.DTO.appliedJobsDTO;
import com.devexpo.demo.entity.Education;
import com.devexpo.demo.entity.Internships;
import com.devexpo.demo.entity.Languages;
import com.devexpo.demo.entity.Projects;
import com.devexpo.demo.entity.applicationDTO;
import com.devexpo.demo.entity.applications;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.entity.jobs;
import com.devexpo.demo.entity.resumes;
import com.devexpo.demo.repository.applicationRepository;
import com.devexpo.demo.repository.jobSeekerRepo;
import com.devexpo.demo.repository.jobsRepository;
import com.devexpo.demo.repository.resumeRepository;

@Service
public class applicationServices {
    @Autowired
    applicationRepository applicationRepository;
    @Autowired
    jobSeekerRepo jobSeekerRepo;
     
    @Autowired
    jobsRepository jobsRepository;
     
    @Autowired
    resumeRepository resumeRepository;
  
   public applications saveApplications(ApplicationRequestDTO dto) {

    if (dto.getJobId() == null || dto.getSeekerId() == null) {
        throw new RuntimeException("JobId or SeekerId is missing");
    }

    jobs job = jobsRepository.findById(dto.getJobId())
            .orElseThrow(() -> new RuntimeException("Job not found"));

    jobSeekers seeker = jobSeekerRepo.findById(dto.getSeekerId())
            .orElseThrow(() -> new RuntimeException("Seeker not found"));

    Optional<applications> existing =
            applicationRepository.findByJobAndJobSeekers(job, seeker);

    if (existing.isPresent()) {
        throw new RuntimeException("Already applied ");
    }

    applications app = new applications();
    app.setJob(job);
    app.setJobSeekers(seeker);

   
    if (dto.getResumeId() != null) {
        resumes resume = resumeRepository.findById(dto.getResumeId())
                .orElseThrow(() -> new RuntimeException("Resume not found"));

        app.setResume(resume);
    }

    app.setStatus(dto.getStatus());
    app.setApplied_date(LocalDateTime.now());

    return applicationRepository.save(app);
}

   public List<appliedJobsDTO> getAppliedJobs(Integer seekerId) {

    List<applications> apps = applicationRepository.findByJobSeekersSeekerId(seekerId);

     return apps.stream().map(app -> {

        jobs job = app.getJob();

        String location = "";
        if (job.getDistrict() != null && job.getState() != null) {
            location = job.getDistrict().getName() + ", " + job.getState().getName();
        }

        String resumeUrl = null;
        if (app.getResume() != null && app.getResume().getResume_file() != null) {
            resumeUrl = "http://localhost:8081/uploads/" +
                        app.getResume().getResume_file();
        }

        return new appliedJobsDTO(
                job.getJob_id(),
                job.getJob_title(),
                job.getRecruiters().getCompany_name(),
                location,
                app.getStatus(),
                app.getApplied_date(),
                resumeUrl
        );

    }).toList();
}
      public List<ApplicationProfileDTO> getAllApplications(Integer recruiterId) {

    List<applications> apps =
        applicationRepository.findByRecruiterIdWithResume(recruiterId); 

    return apps.stream().map(app -> {

        jobs job = app.getJob();
        jobSeekers seeker = app.getJobSeekers();

        // ================= LOCATION =================
        String location = null;
        if (job != null && job.getDistrict()!= null && job.getState() != null) {
            location = job.getDistrict().getName() + ", " + job.getState().getName();
        }

        // ================= RESUME =================
        String resumeUrl = null;
        if (app.getResume() != null && app.getResume().getResume_file() != null) {
            resumeUrl = "http://localhost:8081/uploads/" +
                    app.getResume().getResume_file();
        }

        // ================= SEEKER DETAILS =================
        String name = null, email = null, phone = null;
        String skills = null, experience = null;
        String profileSummary = null, gender = null;

        List<Education> educationList = null;
        List<Projects> projects = null;
        List<Internships> internships = null;
        List<Languages> languages = null;

        if (seeker != null) {

            if (seeker.getUsers() != null) {
                name = seeker.getUsers().getName();
                email = seeker.getUsers().getEmail();
            }

            phone = seeker.getPhone();
            skills = seeker.getSkills();
            experience = seeker.getExperience();
            profileSummary = seeker.getProfile_summary();
            gender = seeker.getGender();

            educationList = seeker.getEducationList();
            projects = seeker.getProjects();
            internships = seeker.getInternships();
            languages = seeker.getLanguages();
        }

        // ================= RETURN DTO =================
        return new ApplicationProfileDTO(
                app.getApplication_id(),
                job != null ? job.getJob_title() : null,
                job != null && job.getRecruiters() != null
                        ? job.getRecruiters().getCompany_name()
                        : null,
                location,
                name,
                email,
                phone,
                skills,
                experience,
                profileSummary,
                gender,
                educationList,
                projects,
                internships,
                languages,
                app.getStatus(),
                app.getApplied_date(),
                resumeUrl
        );

    }).toList();
}

    // public List<applications> getAllApplications(){
    //     return applicationRepository.findAll();
    // }

    public List<applicationDTO> getAllApplicationss() {
    List<applications> apps = applicationRepository.findAll();

    return apps.stream().map(app -> {
        applicationDTO dto = new applicationDTO();

        dto.setApplicationId(app.getApplication_id());
        dto.setJobTitle(app.getJob().getJob_title());
        dto.setCompanyName(app.getJob().getRecruiters().getCompany_name());
        dto.setApplicantName(app.getJobSeekers().getUsers().getName());
        dto.setStatus(app.getStatus());
        dto.setAppliedDate(app.getApplied_date());

        return dto;
    }).toList();

    }

    public applications updateApplication(Integer id, applicationDTO dto) {

    Optional<applications> optionalApp = applicationRepository.findById(id);

    if (optionalApp.isPresent()) {

        applications existingApp = optionalApp.get();
        existingApp.setStatus(dto.getStatus());
        existingApp.setApplied_date(dto.getAppliedDate());

        return applicationRepository.save(existingApp);

    } else {
        throw new RuntimeException("Application not found");
    }
}
    public applications updateStatus(Integer id, String status) {
    applications app = applicationRepository.findById(id).orElseThrow();
    app.setStatus(status);
    return applicationRepository.save(app);
}
    
}



