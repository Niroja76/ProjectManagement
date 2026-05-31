package com.niroja.project.controller;

import com.niroja.project.dto.ProjectDTO;
import com.niroja.project.response.ApiResponse;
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

    @PostMapping
    public ResponseEntity<ApiResponse<ProjectDTO>> createProject(
            @Valid @RequestBody ProjectDTO projectDTO) {
        ProjectDTO saved = projectService.createProject(projectDTO);
        return new ResponseEntity<>(
                ApiResponse.success("Project created successfully", saved),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectDTO>> getProjectById(
            @PathVariable("id") Long projectId) {
        ProjectDTO projectDTO = projectService.getProjectById(projectId);
        return ResponseEntity.ok(
                ApiResponse.success("Project fetched successfully", projectDTO));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjectDTO>>> getAllProjects() {
        List<ProjectDTO> projects = projectService.getAllProjects();
        return ResponseEntity.ok(
                ApiResponse.success("Projects fetched successfully", projects));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProjectDTO>> updateProject(
            @PathVariable("id") Long projectId,
            @Valid @RequestBody ProjectDTO projectDTO) {
        ProjectDTO updated = projectService.updateProject(projectId, projectDTO);
        return ResponseEntity.ok(
                ApiResponse.success("Project updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProject(
            @PathVariable("id") Long projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.ok(
                ApiResponse.success("Project deleted successfully", null));
    }
}