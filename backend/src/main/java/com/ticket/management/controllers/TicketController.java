package com.ticket.management.controllers;

import com.ticket.management.entity.Ticket;
import com.ticket.management.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping("/event/{eventId}")
    public List<Ticket> getTicketsByEvent(@PathVariable Long eventId) {
        return ticketService.getTicketsByEvent(eventId);
    }

    @PostMapping("/reserve/{ticketId}")
    public ResponseEntity<Ticket> reserveTicket(@PathVariable Long ticketId) {
        Ticket reserved = ticketService.reserveTicket(ticketId);
        return reserved != null ? ResponseEntity.ok(reserved) : ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicket(@PathVariable Long id) {
        Ticket ticket = ticketService.getTicket(id);
        return ticket != null ? ResponseEntity.ok(ticket) : ResponseEntity.notFound().build();
    }
}
