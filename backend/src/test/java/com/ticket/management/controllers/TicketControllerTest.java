package com.ticket.management.controllers;

import com.ticket.management.entity.Ticket;
import com.ticket.management.services.TicketService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TicketControllerTest {

    @InjectMocks
    private TicketController ticketController;

    @Mock
    private TicketService ticketService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getTicketsByEvent_ShouldReturnListOfTickets() {
        // Given
        Long eventId = 1L;
        List<Ticket> expectedTickets = Collections.singletonList(new Ticket());

        when(ticketService.getTicketsByEvent(eventId)).thenReturn(expectedTickets);

        // When
        List<Ticket> result = ticketController.getTicketsByEvent(eventId);

        // Then
        assertEquals(expectedTickets.size(), result.size(), "Should return the same number of tickets");
        verify(ticketService, times(1)).getTicketsByEvent(eventId);
    }

    @Test
    void getTicketsByEvent_ShouldReturnEmptyList() {
        // Given
        Long eventId = 2L;
        when(ticketService.getTicketsByEvent(eventId)).thenReturn(Collections.emptyList());

        // When
        List<Ticket> result = ticketController.getTicketsByEvent(eventId);

        // Then
        assertTrue(result.isEmpty(), "Should return an empty list when no tickets are found");
        verify(ticketService, times(1)).getTicketsByEvent(eventId);
    }

    @Test
    void reserveTicket_ShouldReturnReservedTicket() {
        // Given
        Long ticketId = 1L;
        Ticket ticketToReserve = new Ticket();
        when(ticketService.reserveTicket(ticketId)).thenReturn(ticketToReserve);

        // When
        ResponseEntity<Ticket> response = ticketController.reserveTicket(ticketId);

        // Then
        assertEquals(ResponseEntity.ok(ticketToReserve), response, "Should return the reserved ticket");
        verify(ticketService, times(1)).reserveTicket(ticketId);
    }

    @Test
    void reserveTicket_ShouldReturnNotFound() {
        // Given
        Long ticketId = 1L;
        when(ticketService.reserveTicket(ticketId)).thenReturn(null);

        // When
        ResponseEntity<Ticket> response = ticketController.reserveTicket(ticketId);

        // Then
        assertEquals(ResponseEntity.notFound().build(), response, "Should return not found response for nonexistent ticket");
        verify(ticketService, times(1)).reserveTicket(ticketId);
    }

    @Test
    void getTicket_ShouldReturnTicket() {
        // Given
        Long ticketId = 1L;
        Ticket ticket = new Ticket();
        when(ticketService.getTicket(ticketId)).thenReturn(ticket);

        // When
        ResponseEntity<Ticket> response = ticketController.getTicket(ticketId);

        // Then
        assertEquals(ResponseEntity.ok(ticket), response, "Should return the ticket with the given ID");
        verify(ticketService, times(1)).getTicket(ticketId);
    }

    @Test
    void getTicket_ShouldReturnNotFound() {
        // Given
        Long ticketId = 1L;
        when(ticketService.getTicket(ticketId)).thenReturn(null);

        // When
        ResponseEntity<Ticket> response = ticketController.getTicket(ticketId);

        // Then
        assertEquals(ResponseEntity.notFound().build(), response, "Should return not found response for nonexistent ticket");
        verify(ticketService, times(1)).getTicket(ticketId);
    }
}