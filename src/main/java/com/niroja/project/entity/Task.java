package com.niroja.project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    @NotBlank(message = "Task title is required")
    private String taskTitle;

    private String description;

    private String priority;

    private String status;

    private LocalDate dueDate;

    // Many Tasks -> One Project
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    // Many Tasks -> One Team Member
    @ManyToOne
    @JoinColumn(name = "member_id")
    private TeamMember assignedMember;
}