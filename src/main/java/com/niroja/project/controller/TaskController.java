package com.niroja.project.controller;

import com.niroja.project.dto.TaskDTO;
import com.niroja.project.response.ApiResponse;
import com.niroja.project.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public ResponseEntity<ApiResponse<TaskDTO>> create(
            @Valid @RequestBody TaskDTO dto) {
        TaskDTO saved = service.create(dto);
        return new ResponseEntity<>(
                ApiResponse.success("Task created successfully", saved),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskDTO>> getById(
            @PathVariable Long id) {
        TaskDTO task = service.getById(id);
        return ResponseEntity.ok(
                ApiResponse.success("Task fetched successfully", task));
    }

        @GetMapping
        public ResponseEntity<ApiResponse<Page<TaskDTO>>> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "taskId") String sortBy) {
            Page<TaskDTO> tasks = service.getAllTasks(page, size, sortBy);
            return ResponseEntity.ok(
                ApiResponse.success("Tasks fetched successfully", tasks));
}

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody TaskDTO dto) {
        TaskDTO updated = service.update(id, dto);
        return ResponseEntity.ok(
                ApiResponse.success("Task updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success("Task deleted successfully", null));
    }

}