package com.hackathon.taskmanager.repository;

import com.hackathon.taskmanager.model.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {

    Optional<TeamMember> findByEmail(String email);

    List<TeamMember> findByProjectId(Long projectId);

    boolean existsByEmail(String email);
}
