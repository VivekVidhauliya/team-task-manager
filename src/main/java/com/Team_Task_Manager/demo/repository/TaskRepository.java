package com.Team_Task_Manager.demo.repository;

import com.Team_Task_Manager.demo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}