package com.niroja.project.serviceImpl;

import com.niroja.project.dto.ProjectDTO;
import com.niroja.project.entity.Project;
import com.niroja.project.exception.ResourceNotFoundException;
import com.niroja.project.repository.ProjectRepository;
import com.niroja.project.service.ProjectService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl 
        implements ProjectService {

    private final ProjectRepository projectRepository;

    // CREATE PROJECT
    @Override
    public ProjectDTO createProject(ProjectDTO projectDTO) {

        Project project = mapToEntity(projectDTO);

        Project savedProject =
                projectRepository.save(project);

        return mapToDTO(savedProject);
    }

    // UPDATE PROJECT
    @Override
    public ProjectDTO updateProject(Long projectId,
                                    ProjectDTO projectDTO) {

        Project project =
                projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with ID: "
                                        + projectId));

        project.setProjectName(
                projectDTO.getProjectName());

        project.setDescription(
                projectDTO.getDescription());

        project.setStartDate(
                projectDTO.getStartDate());

        project.setEndDate(
                projectDTO.getEndDate());

        project.setProjectStatus(
                projectDTO.getProjectStatus());

        Project updatedProject =
                projectRepository.save(project);

        return mapToDTO(updatedProject);
    }

    // DELETE PROJECT
    @Override
    public void deleteProject(Long projectId) {

        Project project =
                projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with ID: "
                                        + projectId));

        projectRepository.delete(project);
    }

    // GET PROJECT BY ID
    @Override
    public ProjectDTO getProjectById(Long projectId) {

        Project project =
                projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with ID: "
                                        + projectId));

        return mapToDTO(project);
    }

    // GET ALL PROJECTS
    @Override
    public List<ProjectDTO> getAllProjects() {

        List<Project> projects =
                projectRepository.findAll();

        return projects.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ENTITY -> DTO
    private ProjectDTO mapToDTO(Project project) {

        return ProjectDTO.builder()
                .projectId(project.getProjectId())
                .projectName(project.getProjectName())
                .description(project.getDescription())
                .startDate(project.getStartDate())
                .endDate(project.getEndDate())
                .projectStatus(project.getProjectStatus())
                .build();
    }

    // DTO -> ENTITY
    private Project mapToEntity(ProjectDTO projectDTO) {

        return Project.builder()
                .projectName(projectDTO.getProjectName())
                .description(projectDTO.getDescription())
                .startDate(projectDTO.getStartDate())
                .endDate(projectDTO.getEndDate())
                .projectStatus(projectDTO.getProjectStatus())
                .build();
    }
}