package com.devexpo.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devexpo.demo.DTO.SavedJobsDTO;
import com.devexpo.demo.DTO.appliedJobsDTO;
import com.devexpo.demo.DTO.jobSeekerFullDTO;
import com.devexpo.demo.DTO.jobsDTO;
import com.devexpo.demo.entity.SavedJobs;
import com.devexpo.demo.entity.applications;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.entity.jobs;
import com.devexpo.demo.entity.users;
import com.devexpo.demo.repository.SavedJobsRepoN;
import com.devexpo.demo.repository.applicationRepository;
import com.devexpo.demo.repository.jobSeekerRepo;
import com.devexpo.demo.repository.jobsRepository;
import com.devexpo.demo.repository.usersRepo;

@Service
public class jobSeekersServices {
    @Autowired
    jobSeekerRepo jobSeekerRepo;
    @Autowired
    jobsRepository jobsRepository;
    @Autowired
    applicationRepository applicationRepository;
    @Autowired
    usersRepo usersRepo;

    @Autowired
    SavedJobsRepoN savedJobsRepoN;

    public List<jobSeekers> getAllJobSeekers() {
        return jobSeekerRepo.findAll();
    }

    public List<jobsDTO> getAllJobs() {
        List<jobs> jobList = jobsRepository.findAll();

        return jobList.stream().map(job -> {
            jobsDTO dto = new jobsDTO();

            dto.setJob_id(job.getJob_id());
            dto.setJob_title(job.getJob_title());
            dto.setCompany_name(job.getRecruiters().getCompany_name());

            // BUILD LOCATION
            if (job.getLocation() != null && !job.getLocation().isEmpty()) {
                dto.setLocation(job.getLocation());
            } else if (job.getDistrict() != null && job.getState() != null) {
                dto.setLocation(job.getDistrict().getName() + ", " + job.getState().getName());
            } 
            else {
                dto.setLocation("Location not available");
            }

            dto.setDistrict(job.getDistrict() != null ? job.getDistrict().getName() : null);
            dto.setState(job.getState() != null ? job.getState().getName() : null);

            dto.setJob_description(job.getJob_description());
            dto.setSalary(job.getSalary());
            dto.setRequired_skills(job.getSkillsrequired());
            dto.setPosted_date(job.getPosted_date());

            return dto;
        }).toList();
    }

    public List<jobsDTO> filterJobs(String location, String skillsrequired) {
        List<jobs> jobList = jobsRepository.findByLocationAndSkillsrequiredContaining(location, skillsrequired);

        return jobList.stream().map(job -> {
            jobsDTO dto = new jobsDTO();
            dto.setJob_id(job.getJob_id());
            dto.setJob_title(job.getJob_title());
            dto.setCompany_name(job.getRecruiters().getCompany_name());
            dto.setDistrict(job.getDistrict() != null ? job.getDistrict().getName() : null);
            dto.setState(job.getState() != null ? job.getState().getName() : null);
            dto.setJob_description(job.getJob_description());
            dto.setSalary(job.getSalary());
            dto.setRequired_skills(job.getSkillsrequired());
            dto.setPosted_date(job.getPosted_date());
            return dto;
        }).toList();
    }

    public jobSeekers updateProfile(Integer id, jobSeekerFullDTO dto) {

        jobSeekers existing = jobSeekerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        existing.setPhone(dto.phone);
        existing.setSkills(dto.skills);
        existing.setExperience(dto.experience);
        existing.setProfile_summary(dto.profile_summary);
        existing.setGender(dto.gender);

        if (existing.getEducationList() != null)
            existing.getEducationList().clear();
        else
            existing.setEducationList(new ArrayList<>());

        if (existing.getProjects() != null)
            existing.getProjects().clear();
        else
            existing.setProjects(new ArrayList<>());

        if (existing.getInternships() != null)
            existing.getInternships().clear();
        else
            existing.setInternships(new ArrayList<>());

        if (existing.getLanguages() != null)
            existing.getLanguages().clear();
        else
            existing.setLanguages(new ArrayList<>());

        // ADD NEW DATA
        if (dto.educationList != null) {
            dto.educationList.forEach(e -> {
                e.setSeeker(existing);
                existing.getEducationList().add(e);
            });
        }

        if (dto.projects != null) {
            dto.projects.forEach(p -> {
                p.setSeeker(existing);
                existing.getProjects().add(p);
            });
        }

        if (dto.internships != null) {
            dto.internships.forEach(i -> {
                i.setSeeker(existing);
                existing.getInternships().add(i);
            });
        }

        if (dto.languages != null) {
            dto.languages.forEach(l -> {
                l.setSeeker(existing);
                existing.getLanguages().add(l);
            });
        }

        return jobSeekerRepo.save(existing);
    }

    public List<appliedJobsDTO> getAllAppliedJobs(Integer seekerId) {

        List<applications> applications = applicationRepository.findByJobSeekersSeekerId(seekerId);

        return applications.stream().map(app -> {

            jobs job = app.getJob();

            appliedJobsDTO dto = new appliedJobsDTO();
            dto.setJob_id(job.getJob_id());
            dto.setJob_title(job.getJob_title());
            dto.setCompany_name(job.getRecruiters().getCompany_name());
            dto.setApplied_date(app.getApplied_date());
            return dto;

        }).toList();
    }

    public jobSeekers saveFullProfile(jobSeekerFullDTO dto) {

        users user = usersRepo.findById(dto.userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        jobSeekers seeker;

        // ✅ UPDATE or CREATE
        if (dto.getSeekerId() != null) {
            seeker = jobSeekerRepo.findById(dto.getSeekerId())
                    .orElseThrow(() -> new RuntimeException("Seeker not found"));
        } else {
            seeker = new jobSeekers();
        }

        // ================= BASIC DETAILS =================
        seeker.setUsers(user);
        seeker.setPhone(dto.phone);
        seeker.setSkills(dto.skills);
        seeker.setExperience(dto.experience);
        seeker.setProfile_summary(dto.profile_summary);
        seeker.setGender(dto.gender);

        // ================= EDUCATION =================
        if (dto.educationList != null) {

            if (seeker.getEducationList() == null) {
                seeker.setEducationList(new ArrayList<>());
            } else {
                seeker.getEducationList().clear();
            }

            dto.educationList.forEach(e -> {
                e.setId(null); // important for insert
                e.setSeeker(seeker);
            });

            seeker.getEducationList().addAll(dto.educationList);
        }

        // ================= PROJECTS =================
        if (dto.projects != null) {

            if (seeker.getProjects() == null) {
                seeker.setProjects(new ArrayList<>());
            } else {
                seeker.getProjects().clear();
            }

            dto.projects.forEach(p -> {
                p.setId(null);
                p.setSeeker(seeker);
            });

            seeker.getProjects().addAll(dto.projects);
        }

        // ================= INTERNSHIPS =================
        if (dto.internships != null) {

            if (seeker.getInternships() == null) {
                seeker.setInternships(new ArrayList<>());
            } else {
                seeker.getInternships().clear();
            }

            dto.internships.forEach(i -> {
                i.setId(null);
                i.setSeeker(seeker);
            });

            seeker.getInternships().addAll(dto.internships);
        }

        // ================= LANGUAGES =================
        if (dto.languages != null) {

            if (seeker.getLanguages() == null) {
                seeker.setLanguages(new ArrayList<>());
            } else {
                seeker.getLanguages().clear();
            }

            dto.languages.forEach(l -> {
                l.setId(null);
                l.setSeeker(seeker);
            });

            seeker.getLanguages().addAll(dto.languages);
        }

        return jobSeekerRepo.save(seeker);
    }

    public SavedJobs saveJob(Integer jobId,Integer seekerId) {

        // CHECK ALREADY SAVED

        Optional<SavedJobs> existing = savedJobsRepoN.findByJobs_JobIdAndJobSeekers_SeekerId(jobId,seekerId);

        if (existing.isPresent()) {
            throw new RuntimeException("Job already saved");
        }

        jobs job = jobsRepository.findById(jobId).orElseThrow();

        jobSeekers seeker = jobSeekerRepo.findById(seekerId).orElseThrow();

        SavedJobs saved = new SavedJobs();

        saved.setJobs(job);

        saved.setJobSeekers(seeker);

        return savedJobsRepoN.save(saved);
    }
    // public List<SavedJobs>getSavedJobs(Integer seekerId) {

    // return savedJobsRepoN.findByJobSeekers_SeekerId(seekerId);
    // }

    public List<SavedJobsDTO> getSavedJobs(Integer seekerId) {

        List<SavedJobs> savedJobs = savedJobsRepoN.findByJobSeekers_SeekerId(seekerId);

        return savedJobs.stream().map(saved -> {

                    SavedJobsDTO dto = new SavedJobsDTO();

                    dto.setId(saved.getId());

                    dto.setJob_id(saved.getJobs().getJob_id());

                    dto.setJob_title(saved.getJobs().getJob_title());

                    // COMPANY NAME FROM RECRUITER

                    dto.setCompany_name(saved.getJobs().getRecruiters().getCompany_name());

                    dto.setLocation(saved.getJobs().getLocation());

                    dto.setSalary(saved.getJobs().getSalary());

                    return dto;

                }).toList();
    }

    public Long getSavedJobsCount(

            Integer seekerId) {

        return savedJobsRepoN
                .countByJobSeekers_SeekerId(

                        seekerId);
    }
}
