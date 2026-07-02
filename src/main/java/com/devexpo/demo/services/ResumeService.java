package com.devexpo.demo.services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.entity.resumes;
import com.devexpo.demo.repository.jobSeekerRepo;
import com.devexpo.demo.repository.resumeRepository;



@Service
public class ResumeService {

    @Autowired
    private resumeRepository resumeRepository;

    @Autowired
    private jobSeekerRepo jobSeekerRepo;

     final String uploadDir = "uploads/";

    public resumes uploadResume(MultipartFile file, Integer seekerId) {

        try {
            jobSeekers seeker = jobSeekerRepo.findById(seekerId)
                    .orElseThrow(() -> new RuntimeException("Seeker not found"));

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get(uploadDir + fileName);

            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());

            resumes resume = new resumes();
            resume.setJobSeekers(seeker);
            resume.setResume_file(fileName);

            return resumeRepository.save(resume);
 
        } catch (Exception e) {
            throw new RuntimeException("File upload failed ");
        }
    }

   
    public resumes getResumeBySeeker(Integer seekerId) {
        return resumeRepository
                .findTopByJobSeekersSeekerIdOrderByUploadedDateDesc(seekerId)
                .orElseThrow(() -> new RuntimeException("No resume found"));
    }
}
