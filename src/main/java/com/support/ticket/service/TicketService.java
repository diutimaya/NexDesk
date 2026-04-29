package com.support.ticket.service;

import com.support.ticket.exception.ResourceNotFoundException;
import com.support.ticket.kafka.KafkaProducerService;
import com.support.ticket.model.Status;
import com.support.ticket.model.Ticket;
import com.support.ticket.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @Transactional
    public Ticket createTicket(Ticket ticket) {
        ticket.setStatus(Status.OPEN);
        Ticket savedTicket = ticketRepository.save(ticket);
        
        // Publish event to Kafka
        kafkaProducerService.publishTicketCreated(savedTicket);
        
        return savedTicket;
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with id: " + id));
    }

    @Transactional
    public Ticket updateTicketStatus(Long id, Status status) {
        Ticket ticket = getTicketById(id);
        ticket.setStatus(status);
        Ticket updatedTicket = ticketRepository.save(ticket);

        if (status == Status.RESOLVED) {
            kafkaProducerService.publishTicketResolved(updatedTicket);
        }

        return updatedTicket;
    }
}
