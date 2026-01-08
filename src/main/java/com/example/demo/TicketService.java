package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TicketService {
    
    @Autowired
    private Ticketdao ticketdao;
    
    // Create/Book a new ticket
    public Ticket createTicket(Ticket ticketobj) {
        return ticketdao.save(ticketobj);
    }
    
    // Get all tickets
    public Iterable<Ticket> getAllTickets() {
        return ticketdao.findAll();
    }
    
    // Get a single ticket by ID
    public Ticket getTicket(int id) {
        return ticketdao.findById(id).orElse(null);
    }
    
    // Update an existing ticket
    public Ticket updateTicket(Integer ticketid, Ticket ticketobj) {
        Optional<Ticket> existingOpt = ticketdao.findById(ticketid);
        
        if (existingOpt.isPresent()) {
            Ticket existing = existingOpt.get();
            existing.setPassangerName(ticketobj.getPassangerName());
            existing.setSourceStation(ticketobj.getSourceStation());
            existing.setDestinationStation(ticketobj.getDestinationStation());
            existing.setEmailId(ticketobj.getEmailId());
            return ticketdao.save(existing);
        }
        return null;
    }
    
    // Delete a ticket by ID
    public void deleteTicket(int id) {
        ticketdao.deleteById(id);
    }
}