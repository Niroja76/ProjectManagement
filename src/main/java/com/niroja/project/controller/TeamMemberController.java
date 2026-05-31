package com.niroja.project.controller;

import com.niroja.project.dto.TeamMemberDTO;
import com.niroja.project.service.TeamMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class TeamMemberController {

    @Autowired
    private TeamMemberService service;

    @PostMapping
    public TeamMemberDTO create(@RequestBody TeamMemberDTO dto) {
        return service.create(dto);
    }

    @GetMapping("/{id}")
    public TeamMemberDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<TeamMemberDTO> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public TeamMemberDTO update(@PathVariable Long id, @RequestBody TeamMemberDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }
}