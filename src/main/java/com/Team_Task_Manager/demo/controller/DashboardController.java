package com.Team_Task_Manager.demo.controller;

import com.Team_Task_Manager.demo.entity.Status;
import com.Team_Task_Manager.demo.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final TaskRepository repo;

    @GetMapping
    public Map<String, Long> getStats() {
        long total = repo.count();
        long completed = repo.findAll().stream()
                .filter(t -> t.getStatus() == Status.DONE).count();

        long pending = repo.findAll().stream()
                .filter(t -> t.getStatus() != Status.DONE).count();

        long overdue = repo.findAll().stream()
                .filter(t -> t.getDueDate() != null &&
                        t.getDueDate().isBefore(LocalDate.now()) &&
                        t.getStatus() != Status.DONE)
                .count();

        return Map.of(
                "total", total,
                "completed", completed,
                "pending", pending,
                "overdue", overdue
        );
    }
}