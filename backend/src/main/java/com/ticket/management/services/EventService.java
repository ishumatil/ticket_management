package com.ticket.management.services;

import com.ticket.management.entity.Event;

import java.util.List;
import java.util.Optional;

public interface EventService {

    List<Event> getAllEvents();
    Optional<Event> getEventById(Long eventId);
    Event createEvent(Event event);
    Optional<Event> updateEvent(Long eventId, Event event);
    boolean deleteEvent(Long eventId);
}
