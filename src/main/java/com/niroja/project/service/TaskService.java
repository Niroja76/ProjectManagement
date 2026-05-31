package com.niroja.project.service;

import com.niroja.project.dto.TaskDTO;
import java.util.List;

public interface TaskService {

    TaskDTO create(TaskDTO dto);

    TaskDTO getById(Long id);

    List<TaskDTO> getAll();

    TaskDTO update(Long id, TaskDTO dto);

    void delete(Long id);
}