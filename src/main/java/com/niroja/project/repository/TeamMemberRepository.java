package com.niroja.project.repository;

import com.niroja.project.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamMemberRepository 
        extends JpaRepository<TeamMember, Long> {

}