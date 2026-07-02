package com.devexpo.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.users;

public interface usersRepo extends JpaRepository<users, Integer>{
     users findByEmail(String email);
     users findByVerificationToken(String token);
}
