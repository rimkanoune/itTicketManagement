package de.kanoune.it.ticket.management.services;

import de.kanoune.it.ticket.management.models.Ticket;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class TicketService {

    public Ticket getTicketById(String id) {

        Ticket ticket = new Ticket();
        ticket.setTicketId("3907ffd1-f60a-40c5-a242-c98cec99ba36");
        ticket.setTicketName("Test");
        ticket.setErstellungsdatum(LocalDate.now());
        ticket.setErstellerName("Rim");
        ticket.setTicketContent("this is ticket for DB Zugriff");

        return ticket;

    }

    public List<Ticket> getAllTickets() {

        List<Ticket> allTickets = new ArrayList<>();
        for(int i = 0; i < 10; i++){
            Ticket ticket = mockTicket(i);
            allTickets.add(ticket);
        }
        return allTickets;
    }

    private Ticket mockTicket(int i) {

        Ticket mockTicket = new Ticket();
        mockTicket.setTicketId("3907ffd1-f60a-40c5-a242-c98cec99ba36" + i);
        mockTicket.setTicketName("Test" + i);
        mockTicket.setErstellungsdatum(LocalDate.now());
        mockTicket.setErstellerName("Rim" + i);
        mockTicket.setTicketContent("this is ticket for DB Zugriff" + i);

        return mockTicket;
    }
    public Ticket createTicket(Ticket ticket) {

        return ticket;
    }


}
