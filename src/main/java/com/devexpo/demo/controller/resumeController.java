package com.devexpo.demo.controller;

// import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.devexpo.demo.entity.resumes;
import com.devexpo.demo.services.ResumeService;
//
@RestController
@RequestMapping("/jobseekers")
@CrossOrigin(origins="http://localhost:3000")
public class resumeController {

    @Autowired
    private ResumeService resumeService;

    @PostMapping("/upload-resume")
    public resumes uploadResume(@RequestParam("file") MultipartFile file,@RequestParam("seekerId") Integer seekerId) {
        return resumeService.uploadResume(file, seekerId);
    }

    
    @GetMapping("/{seekerId}/resume")
    public Map<String, Object> getResume(@PathVariable Integer seekerId) {

        resumes res = resumeService.getResumeBySeeker(seekerId);

        Map<String, Object> map = new HashMap<>();
        map.put("resume_id", res.getResume_id());
        map.put("resumeUrl", "http://localhost:8081/uploads/" + res.getResume_file());

        return map;
    }
}