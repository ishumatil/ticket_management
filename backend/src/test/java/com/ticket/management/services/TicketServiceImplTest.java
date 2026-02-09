package com.ticket.management.services;

import com.ticket.management.entity.Ticket;
import com.ticket.management.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TicketServiceImplTest {

    @InjectMocks
    private TicketServiceImpl ticketService;

    @Mock
    private TicketRepository ticketRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getTicketsByEvent_ShouldReturnListOfTickets() {
        // Given
        Long eventId = 1L;
        List<Ticket> expectedTickets = Collections.singletonList(new Ticket());
        when(ticketRepository.findByEventId(eventId)).thenReturn(expectedTickets);

        // When
        List<Ticket> result = ticketService.getTicketsByEvent(eventId);

        // Then
        assertEquals(expectedTickets.size(), result.size(), "Should return the same number of tickets");
        verify(ticketRepository, times(1)).findByEventId(eventId);
    }

    @Test
    void getTicket_ShouldReturnTicket_WhenTicketExists() {
        // Given
        Long ticketId = 1L;
        Ticket ticket = new Ticket();
        when(ticketRepository.findById(ticketId)).thenReturn(Optional.of(ticket));

        // When
        Ticket result = ticketService.getTicket(ticketId);

        // Then
        assertNotNull(result, "Should return the ticket");
        assertEquals(ticket, result, "Returned ticket should match");
        verify(ticketRepository, times(1)).findById(ticketId);
    }

    @Test
    void getTicket_ShouldReturnNull_WhenTicketDoesNotExist() {
        // Given
        Long ticketId = 2L;
        when(ticketRepository.findById(ticketId)).thenReturn(Optional.empty());

        // When
        Ticket result = ticketService.getTicket(ticketId);

        // Then
        assertNull(result, "Should return null for nonexistent ticket");
        verify(ticketRepository, times(1)).findById(ticketId);
    }

    @Test
    void reserveTicket_ShouldReturnReservedTicket_WhenNotAlreadyReserved() {
        // Given
        Long ticketId = 1L;
        Ticket ticket = new Ticket();
        ticket.setReserved(false);
        when(ticketRepository.findById(ticketId)).thenReturn(Optional.of(ticket));
        when(ticketRepository.save(any(Ticket.class))).thenReturn(ticket);

        // When
        Ticket result = ticketService.reserveTicket(ticketId);

        // Then
        assertNotNull(result, "Should return the reserved ticket");
        assertTrue(result.isReserved(), "Ticket should be marked as reserved");
        verify(ticketRepository, times(1)).save(ticket);
    }

    @Test
    void reserveTicket_ShouldNotChangeState_WhenAlreadyReserved() {
        // Given
        Long ticketId = 1L;
        Ticket ticket = new Ticket();
        ticket.setReserved(true);
        when(ticketRepository.findById(ticketId)).thenReturn(Optional.of(ticket));

        // When
        Ticket result = ticketService.reserveTicket(ticketId);

        // Then
        assertNotNull(result, "Should return the ticket");
        assertTrue(result.isReserved(), "Ticket should remain reserved");
        verify(ticketRepository, never()).save(any(Ticket.class));
    }

    @Test
    void reserveTicket_ShouldReturnNull_WhenTicketDoesNotExist() {
        // Given
        Long ticketId = 2L;
        when(ticketRepository.findById(ticketId)).thenReturn(Optional.empty());

        // When
        Ticket result = ticketService.reserveTicket(ticketId);

        // Then
        assertNull(result, "Should return null for nonexistent ticket");
        verify(ticketRepository, times(1)).findById(ticketId);
        verify(ticketRepository, never()).save(any(Ticket.class));
    }
}