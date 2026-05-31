package com.niroja.project.serviceImpl;

import com.niroja.project.dto.TaskDTO;
import com.niroja.project.entity.Task;
import com.niroja.project.repository.TaskRepository;
import com.niroja.project.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public TaskDTO create(TaskDTO dto) {
        return mapToDTO(taskRepository.save(mapToEntity(dto)));
    }

    @Override
    public TaskDTO getById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));
        return mapToDTO(task);
    }

    @Override
    public List<TaskDTO> getAll() {
        return taskRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TaskDTO update(Long id, TaskDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + id));
        task.setTaskTitle(dto.getTaskTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        task.setProjectId(dto.getProjectId());
        task.setMemberId(dto.getMemberId());
        return mapToDTO(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        taskRepository.deleteById(id);
    }

    private TaskDTO mapToDTO(Task task) {
        return TaskDTO.builder()
                .taskId(task.getTaskId())
                .taskTitle(task.getTaskTitle())
                .description(task.getDescription())
                .priority(task.getPriority())
                .status(task.getStatus())
                .dueDate(task.getDueDate())
                .projectId(task.getProjectId())
                .memberId(task.getMemberId())
                .build();
    }

    private Task mapToEntity(TaskDTO dto) {
        return Task.builder()
                .taskTitle(dto.getTaskTitle())
                .description(dto.getDescription())
                .priority(dto.getPriority())
                .status(dto.getStatus())
                .dueDate(dto.getDueDate())
                .projectId(dto.getProjectId())
                .memberId(dto.getMemberId())
                .build();
    }
}