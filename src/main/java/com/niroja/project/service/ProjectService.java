package com.niroja.project.service;

import com.niroja.project.dto.ProjectDTO;

import java.util.List;

public interface ProjectService {

    // Create Project
    ProjectDTO createProject(ProjectDTO projectDTO);

    // Update Project
    ProjectDTO updateProject(Long projectId,
                             ProjectDTO projectDTO);

    // Delete Project
    void deleteProject(Long projectId);

    // Get Project By ID
    ProjectDTO getProjectById(Long projectId);

    // Get All Projects
    List<ProjectDTO> getAllProjects();
}