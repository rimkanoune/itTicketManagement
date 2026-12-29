package de.kanoune.it.ticket.management.controllers;

import de.kanoune.it.ticket.management.models.Ticket;
import de.kanoune.it.ticket.management.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class TicketController {

    @Autowired
    private TicketService service;

    @GetMapping("/ticket")
    public String getTicketName(@RequestParam String ticketName) {
        return "Ticketname is: " + ticketName;
    }

    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable String id){

        return service.getTicketById(id);

    }
    @GetMapping("/alltickets")
    public List<Ticket> getAllTickets() {

        return service.getAllTickets();

    }
    @PostMapping("/ticket")
    public Ticket createTicket(@RequestBody Ticket ticket) {

        return service.createTicket(ticket);
    }

}
