package com.ticket.management.repository;

import com.ticket.management.entity.Event;
import com.ticket.management.entity.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class TicketRepositoryTest {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private EventRepository eventRepository;

    @BeforeEach
    void setUp() {
        ticketRepository.deleteAll();
        eventRepository.deleteAll();
    }

    @Test
    void findByEventId_ShouldReturnTickets_WhenEventIdExists() {
        // Given
        Event event = new Event();
        event.setName("Concert");
        eventRepository.save(event);

        Ticket ticket1 = new Ticket();
        ticket1.setEvent(event);
        ticketRepository.save(ticket1);

        Ticket ticket2 = new Ticket();
        ticket2.setEvent(event);
        ticketRepository.save(ticket2);

        // When
        List<Ticket> tickets = ticketRepository.findByEventId(event.getId()); // Work with Event object

        // Then
        assertThat(tickets).hasSize(2);
    }

    @Test
    void findByEventIdAndIsReservedTrue_ShouldReturnReservedTickets() {
        // Given
        Event event = new Event();
        event.setName("Concert");
        eventRepository.save(event);

        Ticket ticket1 = new Ticket();
        ticket1.setEvent(event);
        ticket1.setReserved(true);
        ticketRepository.save(ticket1);

        Ticket ticket2 = new Ticket();
        ticket2.setEvent(event);
        ticket2.setReserved(false);
        ticketRepository.save(ticket2);

        // When
        List<Ticket> reservedTickets = ticketRepository.findByEventIdAndIsReservedTrue(event.getId());

        // Then
        assertThat(reservedTickets).hasSize(1)
                .first()
                .extracting(Ticket::isReserved)
                .isEqualTo(true);
    }

    @Test
    void findByEventIdAndIsReservedFalse_ShouldReturnAvailableTickets() {
        // Given
        Event event = new Event();
        event.setName("Concert");
        eventRepository.save(event);

        Ticket ticket1 = new Ticket();
        ticket1.setEvent(event);
        ticket1.setReserved(false);
        ticketRepository.save(ticket1);

        Ticket ticket2 = new Ticket();
        ticket2.setEvent(event);
        ticket2.setReserved(true);
        ticketRepository.save(ticket2);

        // When
        List<Ticket> availableTickets = ticketRepository.findByEventIdAndIsReservedFalse(event.getId());

        // Then
        assertThat(availableTickets).hasSize(1)
                .first()
                .extracting(Ticket::isReserved)
                .isEqualTo(false);
    }

    @Test
    void findByEventIdAndSeatNumber_ShouldReturnTickets_WhenSeatNumberExists() {
        // Given
        Event event = new Event();
        event.setName("Concert");
        eventRepository.save(event);

        Ticket ticket1 = new Ticket();
        ticket1.setEvent(event);
        ticket1.setSeatNumber("A1");
        ticketRepository.save(ticket1);

        Ticket ticket2 = new Ticket();
        ticket2.setEvent(event);
        ticket2.setSeatNumber("A2");
        ticketRepository.save(ticket2);

        // When
        List<Ticket> foundTickets = ticketRepository.findByEventIdAndSeatNumber(event.getId(), "A1");

        // Then
        assertThat(foundTickets).hasSize(1)
                .first()
                .extracting(Ticket::getSeatNumber)
                .isEqualTo("A1");
    }

    @Test
    void findByEventIdAndSeatNumber_ShouldReturnEmpty_WhenNoMatchFound() {
        // Given
        Event event = new Event();
        event.setName("Concert");
        eventRepository.save(event);

        Ticket ticket1 = new Ticket();
        ticket1.setEvent(event);
        ticket1.setSeatNumber("A1");
        ticketRepository.save(ticket1);

        // When
        List<Ticket> foundTickets = ticketRepository.findByEventIdAndSeatNumber(event.getId(), "A2");

        // Then
        assertThat(foundTickets).isEmpty();
    }
}