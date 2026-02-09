package com.ticket.management.controllers;

import com.ticket.management.entity.Event;
import com.ticket.management.services.EventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EventControllerTest {

    @InjectMocks
    private EventController eventController;

    @Mock
    private EventService eventService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllEvents_ShouldReturnListOfEvents() {
        // Given
        List<Event> expectedEvents = Collections.singletonList(new Event());

        when(eventService.getAllEvents()).thenReturn(expectedEvents);

        // When
        List<Event> result = eventController.getAllEvents();

        // Then
        assertEquals(expectedEvents.size(), result.size(), "Should return the same number of events");
        verify(eventService, times(1)).getAllEvents();
    }

    @Test
    void getEventById_ShouldReturnEvent() {
        // Given
        Long eventId = 1L;
        Event event = new Event();
        when(eventService.getEventById(eventId)).thenReturn(Optional.of(event));

        // When
        ResponseEntity<Event> response = eventController.getEventById(eventId);

        // Then
        assertEquals(ResponseEntity.ok(event), response, "Should return the event with the given ID");
        verify(eventService, times(1)).getEventById(eventId);
    }

    @Test
    void getEventById_ShouldReturnNotFound() {
        // Given
        Long eventId = 2L;
        when(eventService.getEventById(eventId)).thenReturn(Optional.empty());

        // When
        ResponseEntity<Event> response = eventController.getEventById(eventId);

        // Then
        assertEquals(ResponseEntity.notFound().build(), response, "Should return not found response for nonexistent event");
        verify(eventService, times(1)).getEventById(eventId);
    }

    @Test
    void createEvent_ShouldReturnCreatedEvent() {
        // Given
        Event newEvent = new Event();
        when(eventService.createEvent(newEvent)).thenReturn(newEvent);

        // When
        Event result = eventController.createEvent(newEvent);

        // Then
        assertEquals(newEvent, result, "Should return the created event");
        verify(eventService, times(1)).createEvent(newEvent);
    }

    @Test
    void updateEvent_ShouldReturnUpdatedEvent() {
        // Given
        Long eventId = 1L;
        Event updatedEvent = new Event();
        when(eventService.updateEvent(eq(eventId), any(Event.class))).thenReturn(Optional.of(updatedEvent));

        // When
        ResponseEntity<Event> response = eventController.updateEvent(eventId, updatedEvent);

        // Then
        assertEquals(ResponseEntity.ok(updatedEvent), response, "Should return the updated event");
        verify(eventService, times(1)).updateEvent(eventId, updatedEvent);
    }

    @Test
    void updateEvent_ShouldReturnNotFound() {
        // Given
        Long eventId = 2L;
        Event updatedEvent = new Event();
        when(eventService.updateEvent(eq(eventId), any(Event.class))).thenReturn(Optional.empty());

        // When
        ResponseEntity<Event> response = eventController.updateEvent(eventId, updatedEvent);

        // Then
        assertEquals(ResponseEntity.notFound().build(), response, "Should return not found response for nonexistent event");
        verify(eventService, times(1)).updateEvent(eventId, updatedEvent);
    }

    @Test
    void deleteEvent_ShouldReturnNoContent() {
        // Given
        Long eventId = 1L;
        when(eventService.deleteEvent(eventId)).thenReturn(true);

        // When
        ResponseEntity<Void> response = eventController.deleteEvent(eventId);

        // Then
        assertEquals(ResponseEntity.noContent().build(), response, "Should return no content response for successful deletion");
        verify(eventService, times(1)).deleteEvent(eventId);
    }

    @Test
    void deleteEvent_ShouldReturnNotFound() {
        // Given
        Long eventId = 2L;
        when(eventService.deleteEvent(eventId)).thenReturn(false);

        // When
        ResponseEntity<Void> response = eventController.deleteEvent(eventId);

        // Then
        assertEquals(ResponseEntity.notFound().build(), response, "Should return not found response for nonexistent event");
        verify(eventService, times(1)).deleteEvent(eventId);
    }
}