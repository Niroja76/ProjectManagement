package com.niroja.project.controller;

import com.niroja.project.dto.ProjectDTO;
import com.niroja.project.service.ProjectService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor

public class ProjectController {

    private final ProjectService projectService;

    // CREATE PROJECT
    @PostMapping        
    public ResponseEntity<ProjectDTO> createProject(
            @Valid @RequestBody ProjectDTO projectDTO) {

        ProjectDTO savedProject =
                projectService.createProject(projectDTO);

        return new ResponseEntity<>(
                savedProject,
                HttpStatus.CREATED);
    }

    // GET PROJECT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ProjectDTO> getProjectById(
            @PathVariable("id") Long projectId) {

        ProjectDTO projectDTO =
                projectService.getProjectById(projectId);

        return ResponseEntity.ok(projectDTO);
    }

    // GET ALL PROJECTS
    @GetMapping
    public ResponseEntity<List<ProjectDTO>> getAllProjects() {

        List<ProjectDTO> projects =
                projectService.getAllProjects();

        return ResponseEntity.ok(projects);
    }

    // UPDATE PROJECT
    @PutMapping("/{id}")
    public ResponseEntity<ProjectDTO> updateProject(
            @PathVariable("id") Long projectId,
            @Valid @RequestBody ProjectDTO projectDTO) {

        ProjectDTO updatedProject =
                projectService.updateProject(
                        projectId,
                        projectDTO);

        return ResponseEntity.ok(updatedProject);
    }

    // DELETE PROJECT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(
            @PathVariable("id") Long projectId) {

        projectService.deleteProject(projectId);

        return ResponseEntity.ok(
                "Project deleted successfully");
    }
}