package org.demo;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class TicketServiceImpl implements TicketService {

    Map<Integer, Ticket> tickets;

    public TicketServiceImpl() {
        this.tickets = new HashMap<>();
    }

    @Override
    public Ticket generateTicket(String vehicle, Slot slot) {
        Ticket ticket = null;
        if (slot != null) {
            ticket = new Ticket(vehicle, LocalDateTime.now(), slot.floorNumber, slot.number);
        }
        return ticket;
    }

    @Override
    public Ticket getTicket(int ticketId) {
        return tickets.get(ticketId);
    }
}
