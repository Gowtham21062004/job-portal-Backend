package com.devexpo.demo.services;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.devexpo.demo.DTO.jobSeekersDTO;
import com.devexpo.demo.DTO.updateUserDTO;
import com.devexpo.demo.Security.JwtUtil;
import com.devexpo.demo.entity.ActiveSession;
import com.devexpo.demo.entity.OtpVerification;
import com.devexpo.demo.entity.Recruiters;
import com.devexpo.demo.entity.jobSeekers;
import com.devexpo.demo.entity.users;
import com.devexpo.demo.repository.ActiveSessionRepo;
import com.devexpo.demo.repository.OtpRepository;
import com.devexpo.demo.repository.jobSeekerRepo;
import com.devexpo.demo.repository.recruitersRepo;
import com.devexpo.demo.repository.usersRepo;

@Service
public class userServices {

        @Autowired
        usersRepo usersRepo;

        @Autowired
        jobSeekerRepo jobSeekerRepo;

        @Autowired
        BCryptPasswordEncoder passwordEncoder;

        @Autowired
        emailServices emailServices;

        @Autowired
        OtpRepository otpRepository;

        @Autowired
        EmailServicesOtp emailServicesOtp;

        @Autowired
        recruitersRepo recruitersRepo;

        @Autowired
        JwtUtil jwtUtil;

        @Autowired
        ActiveSessionRepo activeSessionRepo;

        // SAVE USERS

        public users savUsers(users users) {

                String token = UUID.randomUUID().toString();

                users.setVerificationToken(token);

                users.setIsVerified(false);

                users.setPassword(passwordEncoder.encode(users.getPassword()));

                users saveUsers = usersRepo.save(users);

                // AUTO CREATE JOB SEEKER PROFILE

if (
    "JOBSEEKER"

    .equalsIgnoreCase(
            saveUsers.getRole()
    )
) {

    jobSeekers seeker =
            new jobSeekers();

    seeker.setUsers(
            saveUsers
    );

    jobSeekerRepo.save(
            seeker
    );
}

                emailServices.sendVerificationLinkToEmail(saveUsers.getEmail(), token);

                return saveUsers;
        }

        // SEND OTP

        public Map<String, Object> sendOtp(String email) {

                Map<String, Object> response = new HashMap<>();

                users user = usersRepo.findByEmail(email);

                if (user == null) {

                        response.put("status", "error");

                        response.put("message", "User not found");

                        return response;
                }

                if (!user.getIsVerified()) {

                        response.put("status", "error");

                        response.put("message", "Please verify your email first");

                        return response;
                }

                String otp = String.valueOf((int) (Math.random() * 900000) + 100000);

                OtpVerification otpEntity = new OtpVerification();

                otpEntity.setEmail(email);

                otpEntity.setOtp(otp);

                otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

                otpEntity.setUsed(false);

                otpRepository.save(otpEntity);

                emailServicesOtp.sendOtpEmail(email, otp);

                response.put("status", "success");

                response.put("message", "OTP sent successfully");

                return response;
        }

        // VERIFY OTP LOGIN

        public Map<String, Object> verifyOtp(String email, String otpInput) {

                Map<String, Object> response = new HashMap<>();

                users user = usersRepo.findByEmail(email);

                if (user == null) {

                        response.put("status", "error");

                        response.put("message", "User not found");

                        return response;
                }

                OtpVerification otpEntity = otpRepository.findTopByEmailOrderByIdDesc(email).orElse(null);

                if (otpEntity == null) {

                        response.put("status", "error");

                        response.put("message", "No OTP found");

                        return response;
                }

               

                // OTP USED

                if (otpEntity.isUsed()) {

                        response.put("status", "error");

                        response.put("message", "OTP already used");

                        return response;
                }

                // INVALID OTP

                if (!otpEntity.getOtp().equals(otpInput)) {

                        response.put("status", "error");

                        response.put("message", "Invalid OTP");

                        return response;
                }

                // OTP EXPIRED

                if (otpEntity.getExpiryTime().isBefore(LocalDateTime.now())) {

                        response.put("status", "error");

                        response.put("message", "OTP expired");

                        return response;
                }

                // MARK USED

                otpEntity.setUsed(true);

                otpRepository.save(otpEntity);

                // GENERATE TOKEN

                String token = jwtUtil.generateToken(user.getEmail());

                // SAVE ACTIVE SESSION

                ActiveSession activeSession = new ActiveSession();

                activeSession.setUserId(user.getUserId());

                activeSession.setRole(user.getRole());

                activeSession.setToken(token);

                activeSession.setActive(true);

                activeSessionRepo.save(activeSession);

                // RESPONSE

                response.put("status", "success");

                response.put("token", token);

                response.put("user_id", user.getUserId());

                response.put("name", user.getName());

                response.put("email", user.getEmail());

                response.put("role", user.getRole());

                 // JOB SEEKER

if (
    "JOBSEEKER"

    .equalsIgnoreCase(
            user.getRole()
    )
) {

    jobSeekers seeker = jobSeekerRepo.findByUsers_UserId(user.getUserId());

    response.put("seekerId",seeker != null ? seeker.getSeekerId(): null);
}

                // RECRUITER

                if ("RECRUITER".equalsIgnoreCase(user.getRole())) {

                        Recruiters rec = recruitersRepo.findByUserId(user.getUserId());

                        response.put("recruiter_id",rec != null ? rec.getRecruiter_id() : null);
                }

                return response;
        }

        // LOGOUT

        public String logout(Integer userId) {

                // CHECK ACTIVE SESSION

                Optional<ActiveSession> existingSession = activeSessionRepo.findByUserIdAndActive(userId, true);

                // AUTO CLOSE SESSION

                if (existingSession.isPresent()) {

                        ActiveSession session = existingSession.get();

                        session.setActive(false);

                        activeSessionRepo.save(session);

                        return "Logout Successful";
                }

                return "No Active Session";
        }
        // GET USERS

        public List<users> getAllUsers() {

                return usersRepo.findAll();
        }

        // GET JOB SEEKERS

        public List<jobSeekersDTO> getAllJobSeekers() {

                List<jobSeekers> jobSeekersList = jobSeekerRepo.findAll();

                return jobSeekersList.stream().map(seeker -> {

                        jobSeekersDTO dto = new jobSeekersDTO();

                        dto.setName(seeker.getUsers().getName());

                        dto.setEmail(seeker.getUsers().getEmail());

                        dto.setPhone(seeker.getPhone());

                        dto.setSkills(seeker.getSkills());

                        dto.setExperience(seeker.getExperience());

                        dto.setEducation(seeker.getEducation());

                        dto.setResume(seeker.getResume());

                        dto.setEducation_level(seeker.getEducation_level());

                        return dto;

                }).toList();
        }

        // UPDATE USER

        public users updatUsers(Integer id, updateUserDTO dto) {

                Optional<users> optionalUser = usersRepo.findById(id);

                if (optionalUser.isPresent()) {

                        users existingUser = optionalUser.get();

                        existingUser.setName(dto.getName());

                        existingUser.setEmail(dto.getEmail());

                        existingUser.setPassword(dto.getPassword());

                        existingUser.setRole(dto.getRole());

                        return usersRepo.save(existingUser);

                } else {

                        throw new RuntimeException(
                                        "User not found");
                }
        }

        // DELETE USER

        public String deleteUser(Integer id) {

                if (usersRepo.existsById(id)) {

                        usersRepo.deleteById(id);

                        return "User deleted successfully";

                } else {

                        throw new RuntimeException("User not found");
                }
        }

        // RESET PASSWORD

        public String resetPassword(String email, String newPassword) {

                users user = usersRepo.findByEmail(email);

                if (user == null) {

                        throw new RuntimeException("User not found with this email");
                }

                user.setPassword(passwordEncoder.encode(newPassword));

                usersRepo.save(user);

                return "Password updated successfully";
        }

        // GENERATE TOKEN

        public String generateToken() {

                return UUID.randomUUID().toString();
        }

        // VERIFY EMAIL

        public String verifyEmail(String token) {

                users user = usersRepo.findByVerificationToken(token);

                if (user == null) {

                        return "Invalid Token";
                }

                user.setIsVerified(true);

                user.setVerificationToken(null);

                usersRepo.save(user);

                return "Email Verified Successfully";
        }
}