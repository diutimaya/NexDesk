package com.support.ticket.kafka;

import com.support.ticket.model.Agent;
import com.support.ticket.model.Ticket;
import com.support.ticket.repository.AgentRepository;
import com.support.ticket.repository.TicketRepository;
import com.support.ticket.model.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class KafkaConsumerService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private AgentRepository agentRepository;

    @KafkaListener(topics = "ticket-created", groupId = "ticket-group")
    @Transactional
    public void consumeTicketCreated(Ticket ticketFromKafka) {
        // Fetch the latest ticket from DB
        Optional<Ticket> ticketOpt = ticketRepository.findById(ticketFromKafka.getId());
        if (ticketOpt.isPresent()) {
            Ticket ticket = ticketOpt.get();
            
            if (ticket.getAssignedAgent() == null) {
                // Find an available agent
                Optional<Agent> agentOpt = agentRepository.findFirstByIsAvailableTrue();
                
                if (agentOpt.isPresent()) {
                    Agent agent = agentOpt.get();
                    ticket.setAssignedAgent(agent);
                    ticket.setStatus(Status.IN_PROGRESS);
                    ticketRepository.save(ticket);
                    
                    System.out.println("Assigned Ticket ID " + ticket.getId() + " to Agent " + agent.getName());
                } else {
                    System.out.println("No available agent found for Ticket ID " + ticket.getId());
                }
            }
        }
    }
}
