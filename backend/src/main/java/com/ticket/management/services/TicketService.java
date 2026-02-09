package com.ticket.management.services;

import com.ticket.management.entity.Ticket;

import java.util.List;

public interface TicketService {

    List<Ticket> getTicketsByEvent(Long eventId);
    Ticket reserveTicket(Long ticketId);
    Ticket getTicket(Long ticketId);
}
