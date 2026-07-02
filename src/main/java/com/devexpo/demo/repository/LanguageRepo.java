package com.devexpo.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devexpo.demo.entity.Languages;

public interface LanguageRepo extends JpaRepository<Languages, Integer>{

}
