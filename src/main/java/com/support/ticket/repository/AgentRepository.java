package com.support.ticket.repository;

import com.support.ticket.model.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, Long> {
    List<Agent> findByIsAvailableTrue();
    Optional<Agent> findFirstByIsAvailableTrue();
}
