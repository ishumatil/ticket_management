package com.ticket.management.services;

import com.ticket.management.entity.Event;
import com.ticket.management.repository.EventRepository;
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

class EventServiceImplTest {

    @InjectMocks
    private EventServiceImpl eventService;

    @Mock
    private EventRepository eventRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllEvents_ShouldReturnAllEvents() {
        // Given
        List<Event> expectedEvents = Collections.singletonList(new Event());
        when(eventRepository.findAll()).thenReturn(expectedEvents);

        // When
        List<Event> result = eventService.getAllEvents();

        // Then
        assertEquals(expectedEvents.size(), result.size(), "Should return all events");
        verify(eventRepository, times(1)).findAll();
    }

    @Test
    void getEventById_ShouldReturnEvent_whenEventExists() {
        // Given
        Long eventId = 1L;
        Event event = new Event();
        when(eventRepository.findById(eventId)).thenReturn(Optional.of(event));

        // When
        Optional<Event> result = eventService.getEventById(eventId);

        // Then
        assertTrue(result.isPresent(), "Should return an event");
        assertEquals(event, result.get(), "Returned event should match");
        verify(eventRepository, times(1)).findById(eventId);
    }

    @Test
    void getEventById_ShouldReturnEmptyOptional_whenEventDoesNotExist() {
        // Given
        Long eventId = 2L;
        when(eventRepository.findById(eventId)).thenReturn(Optional.empty());

        // When
        Optional<Event> result = eventService.getEventById(eventId);

        // Then
        assertFalse(result.isPresent(), "Should return an empty optional");
        verify(eventRepository, times(1)).findById(eventId);
    }

    @Test
    void createEvent_ShouldReturnCreatedEvent() {
        // Given
        Event newEvent = new Event();
        when(eventRepository.save(any(Event.class))).thenReturn(newEvent);

        // When
        Event result = eventService.createEvent(newEvent);

        // Then
        assertEquals(newEvent, result, "Should return the created event");
        verify(eventRepository, times(1)).save(newEvent);
    }

    @Test
    void updateEvent_ShouldReturnUpdatedEvent_whenEventExists() {
        // Given
        Long eventId = 1L;
        Event updatedEvent = new Event();
        Event existingEvent = new Event();
        when(eventRepository.findById(eventId)).thenReturn(Optional.of(existingEvent));
        when(eventRepository.save(existingEvent)).thenReturn(existingEvent);

        // When
        Optional<Event> result = eventService.updateEvent(eventId, updatedEvent);

        // Then
        assertTrue(result.isPresent(), "Should return an updated event");
        verify(eventRepository, times(1)).findById(eventId);
        verify(eventRepository, times(1)).save(existingEvent);
    }

    @Test
    void updateEvent_ShouldReturnEmptyOptional_whenEventDoesNotExist() {
        // Given
        Long eventId = 1L;
        Event updatedEvent = new Event();
        when(eventRepository.findById(eventId)).thenReturn(Optional.empty());

        // When
        Optional<Event> result = eventService.updateEvent(eventId, updatedEvent);

        // Then
        assertFalse(result.isPresent(), "Should return an empty optional");
        verify(eventRepository, times(1)).findById(eventId);
        verify(eventRepository, never()).save(any(Event.class)); // Should not save if not found
    }

    @Test
    void deleteEvent_ShouldReturnTrue_whenEventExists() {
        // Given
        Long eventId = 1L;
        when(eventRepository.existsById(eventId)).thenReturn(true);

        // When
        boolean result = eventService.deleteEvent(eventId);

        // Then
        assertTrue(result, "Should return true for successful deletion");
        verify(eventRepository, times(1)).deleteById(eventId);
    }

    @Test
    void deleteEvent_ShouldReturnFalse_whenEventDoesNotExist() {
        // Given
        Long eventId = 2L;
        when(eventRepository.existsById(eventId)).thenReturn(false);

        // When
        boolean result = eventService.deleteEvent(eventId);

        // Then
        assertFalse(result, "Should return false when trying to delete a nonexistent event");
        verify(eventRepository, never()).deleteById(eventId); // Should not attempt to delete
    }
}