package com.niroja.project.controller;

import com.niroja.project.dto.TeamMemberDTO;
import com.niroja.project.response.ApiResponse;
import com.niroja.project.service.TeamMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class TeamMemberController {

    private final TeamMemberService service;

    @PostMapping
    public ResponseEntity<ApiResponse<TeamMemberDTO>> create(
            @Valid @RequestBody TeamMemberDTO dto) {
        TeamMemberDTO saved = service.create(dto);
        return new ResponseEntity<>(
                ApiResponse.success("Team member created successfully", saved),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TeamMemberDTO>> getById(
            @PathVariable Long id) {
        TeamMemberDTO member = service.getById(id);
        return ResponseEntity.ok(
                ApiResponse.success("Team member fetched successfully", member));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TeamMemberDTO>>> getAll() {
        List<TeamMemberDTO> members = service.getAll();
        return ResponseEntity.ok(
                ApiResponse.success("Team members fetched successfully", members));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TeamMemberDTO>> update(
            @PathVariable Long id,
            @Valid @RequestBody TeamMemberDTO dto) {
        TeamMemberDTO updated = service.update(id, dto);
        return ResponseEntity.ok(
                ApiResponse.success("Team member updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(
                ApiResponse.success("Team member deleted successfully", null));
    }
}