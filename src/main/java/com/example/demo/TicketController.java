package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TicketController {
    @Autowired
    private TicketService ticketservice;

    // ✅ Book a ticket
    @PostMapping("/book")
    public Ticket bookTicket(@RequestBody Ticket ticketobj) {
        return ticketservice.createTicket(ticketobj);
    }

    // ✅ View ticket by ID
    @GetMapping("/{ticketid}")
    public Ticket getTicket(@PathVariable("ticketid") int ticketid) {
        return ticketservice.getTicket(ticketid);
    }

    // ✅ Update ticket by ID
    @PutMapping("/update/{ticketid}")
    public Ticket updateTicket(@PathVariable("ticketid") int ticketid, @RequestBody Ticket ticketobj) {
        return ticketservice.updateTicket(ticketid, ticketobj);
    }

    // ✅ Delete ticket by ID
    @DeleteMapping("/delete/{ticketid}")
    public void deleteTicket(@PathVariable("ticketid") int ticketid) {
        ticketservice.deleteTicket(ticketid);
    }

    // ✅ Get all tickets (admin/debug)
    @GetMapping("/all")
    public Iterable<Ticket> getAllTickets() {
        return ticketservice.getAllTickets();
    }
}