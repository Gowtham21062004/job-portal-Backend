package com.devexpo.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.Projects;

public interface ProjectsRepo extends JpaRepository<Projects, Integer>{

}
