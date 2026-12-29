package de.kanoune.it.ticket.management.models;


import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Ticket {

    private String ticketId;
    private String ticketName;
    private String erstellerName;
    private LocalDate erstellungsdatum;
    private String ticketContent;

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketName() {
        return ticketName;
    }

    public void setTicketName(String ticketName) {
        this.ticketName = ticketName;
    }

    public String getErstellerName() {
        return erstellerName;
    }

    public void setErstellerName(String erstellerName) {
        this.erstellerName = erstellerName;
    }

    public LocalDate getErstellungsdatum() {
        return erstellungsdatum;
    }

    public void setErstellungsdatum(LocalDate erstellungsdatum) {
        this.erstellungsdatum = erstellungsdatum;
    }

    public String getTicketContent() {
        return ticketContent;
    }

    public void setTicketContent(String ticketContent) {
        this.ticketContent = ticketContent;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Objects.equals(ticketId, ticket.ticketId) && Objects.equals(ticketName, ticket.ticketName) && Objects.equals(erstellerName, ticket.erstellerName) && Objects.equals(erstellungsdatum, ticket.erstellungsdatum) && Objects.equals(ticketContent, ticket.ticketContent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticketId, ticketName, erstellerName, erstellungsdatum, ticketContent);
    }
}
