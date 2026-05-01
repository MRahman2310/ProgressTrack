package com.motiur.repo;

import com.motiur.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    // Basic CRUD operations JpaRepository se mil jayenge
}