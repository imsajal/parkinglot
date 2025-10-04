package org.demo;

public interface TicketService {
    Ticket generateTicket(String vehicle, Slot slot);
    Ticket getTicket(int ticketId);
}
