package com.devexpo.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devexpo.demo.DTO.jobSeekersDTO;
import com.devexpo.demo.DTO.jobsDTO;
import com.devexpo.demo.DTO.recruitersDTO;
import com.devexpo.demo.DTO.updateUserDTO;
import com.devexpo.demo.entity.users;
import com.devexpo.demo.repository.usersRepo;
import com.devexpo.demo.services.jobSeekersServices;
import com.devexpo.demo.services.recruitersServices;
import com.devexpo.demo.services.userServices;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class userController {
    @Autowired
    userServices userServices;
    @Autowired
    jobSeekersServices jobSeekersServices;
    @Autowired
    recruitersServices recruitersServices;
    @Autowired
    usersRepo usersRepo;

    @PostMapping("/users")
    public users savUsers(@RequestBody users users) {
        return userServices.savUsers(users);
    }

    @GetMapping("/verify-email")
    public String verifyEmail(@RequestParam String token) {

        return userServices.verifyEmail(token);

    }

    // @PostMapping("/login")
    // public Map<String, Object> login(@RequestBody users users) {

    @PostMapping("/sendotp")
    public Map<String, Object> sendOtp(@RequestParam String email) {
        return userServices.sendOtp(email);
    }

    @PostMapping("/verifyotp")
    public Map<String, Object> verifyOtp(@RequestParam String email, @RequestParam String otp) {
        return userServices.verifyOtp(email, otp);
    }

    @GetMapping("/admin/users")
    public List<users> getAllUsers() {
        return userServices.getAllUsers();
    }

    @GetMapping("/admin/alljobs")
    public List<jobsDTO> getAllJobs() {
        return jobSeekersServices.getAllJobs();
    }
    

    @GetMapping("/admin/alljobSeekers")
    public List<jobSeekersDTO> getAllJobSeekers() {
        return userServices.getAllJobSeekers();
    }

    @GetMapping("/admin/recruiters")
    public List<recruitersDTO> getAllrecruiters() {
        return recruitersServices.getAllRecruiters();
    }

    @PutMapping("/users/{id}")
    public users updateUsers(@PathVariable Integer id, @RequestBody updateUserDTO dto) {
        return userServices.updatUsers(id, dto);
    }

    @DeleteMapping("/users/{id}")
    public String delUsers(@PathVariable Integer id) {
        return userServices.deleteUser(id);
    }

    @PostMapping("/ResetPassword")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        String response = userServices.resetPassword(email, password);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/ForgetPassword")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> request) {

        String email = request.get("email");

        users user = usersRepo.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("Email not found");
        }

        return ResponseEntity.ok("Email verified");
    }

    @PostMapping("/logout")

    public String logout(

            @RequestParam Integer userId

    ) {
 
        return userServices
                .logout(userId);
    }
}