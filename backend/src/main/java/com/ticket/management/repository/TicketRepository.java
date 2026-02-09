package com.ticket.management.repository;

import com.ticket.management.entity.Ticket;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByEventId(Long eventId);

    List<Ticket> findByEventIdAndIsReservedTrue(Long eventId);

    List<Ticket> findByEventIdAndIsReservedFalse(Long eventId);

    List<Ticket> findByEventIdAndSeatNumber(Long eventId, String seatNumber);
}
