package com.devexpo.demo.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.jobSeekers;


public interface jobSeekerRepo extends JpaRepository<jobSeekers, Integer>{
   List<jobSeekers> findByUsersUserId(Integer userId);

   jobSeekers findByUsers_UserId(
        Integer userId
);

}
