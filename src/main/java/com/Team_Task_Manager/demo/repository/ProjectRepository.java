package com.Team_Task_Manager.demo.repository;

import com.Team_Task_Manager.demo.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
