package com.accenture.UniversitaRest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.accenture.UniversitaRest.model.Blog;

public interface BlogRepository extends JpaRepository<Blog,Long> {

} 
