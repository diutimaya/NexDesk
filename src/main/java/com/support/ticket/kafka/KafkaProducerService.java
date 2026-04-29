package com.support.ticket.kafka;

import com.support.ticket.model.Ticket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final String TICKET_CREATED_TOPIC = "ticket-created";
    private static final String TICKET_RESOLVED_TOPIC = "ticket-resolved";

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void publishTicketCreated(Ticket ticket) {
        kafkaTemplate.send(TICKET_CREATED_TOPIC, String.valueOf(ticket.getId()), ticket);
    }

    public void publishTicketResolved(Ticket ticket) {
        kafkaTemplate.send(TICKET_RESOLVED_TOPIC, String.valueOf(ticket.getId()), ticket);
    }
}
