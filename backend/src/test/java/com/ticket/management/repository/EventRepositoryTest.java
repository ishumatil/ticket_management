package com.ticket.management.repository;

import com.ticket.management.entity.Event;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class EventRepositoryTest {

    @Autowired
    private EventRepository eventRepository;

    // To clean up the data or create a data
    @BeforeEach
    void setUp() {
    }

    @Test
    void findByNameContainingIgnoreCase_ShouldReturnEvents_WhenNameContainsSubstring() {
        // Given
        Event event1 = new Event();
        event1.setName("Concert");
        eventRepository.save(event1);

        Event event2 = new Event();
        event2.setName("Theater Concert");
        eventRepository.save(event2);

        // When
        List<Event> events = eventRepository.findByNameContainingIgnoreCase("concert");

        // Then
        assertEquals(2, events.size(), "Should return both events matching the substring");
        assertTrue(events.stream().anyMatch(event -> event.getName().equals("Concert")));
        assertTrue(events.stream().anyMatch(event -> event.getName().equals("Theater Concert")));
    }

    @Test
    void findByNameContainingIgnoreCase_ShouldReturnEmpty_WhenNoEventsMatch() {
        // When
        List<Event> events = eventRepository.findByNameContainingIgnoreCase("nonexistent");

        // Then
        assertTrue(events.isEmpty(), "Should return an empty list when no events match");
    }
}