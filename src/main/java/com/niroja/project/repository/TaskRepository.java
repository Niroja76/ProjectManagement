package com.niroja.project.repository;

import com.niroja.project.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository 
        extends JpaRepository<Task, Long> {

}