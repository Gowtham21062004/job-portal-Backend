package com.devexpo.demo.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devexpo.demo.DTO.recruitersDTO;
import com.devexpo.demo.entity.Recruiters;
import com.devexpo.demo.entity.applicationDTO;
import com.devexpo.demo.entity.applications;
import com.devexpo.demo.entity.resumes;
import com.devexpo.demo.entity.users;
import com.devexpo.demo.repository.applicationRepository;
import com.devexpo.demo.repository.jobsRepository;
import com.devexpo.demo.repository.recruitersRepo;
import com.devexpo.demo.repository.resumeRepository;
import com.devexpo.demo.repository.usersRepo;

@Service
public class recruitersServices {

    @Autowired
    recruitersRepo recruitersRepo;

    @Autowired
    applicationRepository applicationRepository;

    @Autowired
    usersRepo userRepository;

    @Autowired
    resumeRepository resumeRepository;

    @Autowired
    jobsRepository jobsRepository;

    public Recruiters saveRecruiters(Recruiters recruiters) {

        if (recruiters.getUsers() == null || recruiters.getUsers().getUserId() == null) {
            throw new RuntimeException("User ID is required");
        }

        Integer userId = recruiters.getUsers().getUserId();

        users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getRole().equalsIgnoreCase("recruiter")) {
            throw new RuntimeException("Only recruiter users allowed");
        }

        recruiters.setUsers(user); // attach managed entity

        return recruitersRepo.save(recruiters);
    }

    public List<applicationDTO> getAllApplications() {

        List<applications> apps = applicationRepository.findAll();

        List<applicationDTO> dtoList = new ArrayList<>();

        for (applications app : apps) {

            applicationDTO dto = new applicationDTO();

            dto.setApplicationId(app.getApplication_id());

            if (app.getJob() != null) {
                dto.setJobTitle(app.getJob().getJob_title());
                dto.setCompanyName(app.getJob().getRecruiters().getCompany_name());
            }

            if (app.getJobSeekers() != null &&
                    app.getJobSeekers().getUsers() != null) {

                dto.setApplicantName(
                        app.getJobSeekers().getUsers().getName());
            }

            dto.setStatus(app.getStatus());
            dto.setAppliedDate(app.getApplied_date());

            dtoList.add(dto);
        }

        return dtoList;
    }

    public List<recruitersDTO> getAllRecruiters() {
        List<Recruiters> recruitersList = recruitersRepo.findAll();

        return recruitersList.stream().map(recruiters -> {
            recruitersDTO dto = new recruitersDTO();

            dto.setRecruiter_id(recruiters.getRecruiter_id());
            dto.setRecruiter_name(recruiters.getUsers().getName());
            dto.setRecruiter_email(recruiters.getUsers().getEmail());
            dto.setCompany_name(recruiters.getCompany_name());
            dto.setCompany_location(recruiters.getCompany_location());
            dto.setCompany_website(recruiters.getCompany_website());

            return dto;
        }).toList();

    }

    public List<resumes> getAllResumes() {
        return resumeRepository.findAll();
    }

    public Recruiters updateRecruiter(

            Integer userId,

            recruitersDTO dto) {

        Recruiters existingRecruiter =

                recruitersRepo
                        .findByUsers_UserId(userId)

                        .orElseThrow(() ->

                        new RuntimeException(
                                "Recruiter not found"));

        existingRecruiter.setCompany_name(
                dto.getCompany_name());

        existingRecruiter.setCompany_location(
                dto.getCompany_location());

        existingRecruiter.setCompany_website(
                dto.getCompany_website());

        existingRecruiter.setContact_email(
                dto.getRecruiter_email());

        existingRecruiter.setContant_person_name(
                dto.getRecruiter_name());

        return recruitersRepo.save(
                existingRecruiter);
    }

    public void deleteJob(Integer jobId) {
        jobsRepository.deleteById(jobId);
    }

}
