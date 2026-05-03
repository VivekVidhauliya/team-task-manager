package com.Team_Task_Manager.demo.controller;

import com.Team_Task_Manager.demo.entity.Project;
import com.Team_Task_Manager.demo.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectRepository repo;

    @PostMapping
    public Project create(@RequestBody Project project) {
        return repo.save(project);
    }

    @GetMapping
    public List<Project> getAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Project getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}