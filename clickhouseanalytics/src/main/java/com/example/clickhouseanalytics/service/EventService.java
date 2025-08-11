package com.example.clickhouseanalytics.service;

import com.example.clickhouseanalytics.dto.EventActionCount;
import com.example.clickhouseanalytics.dto.EventCountPerUser;
import com.example.clickhouseanalytics.model.Event;
import com.example.clickhouseanalytics.repository.EventRepository;
import com.example.clickhouseanalytics.repository.PostgresEventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private PostgresEventRepository postgresEventRepository;

    public void logEvent(Event event) {
        eventRepository.logEvent(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.getAllEvents();
    }

    public int getTotalEventCount() {
        return eventRepository.getTotalEventCount();
    }

    public List<EventCountPerUser> getEventCountPerUser() {
        return eventRepository.getEventCountPerUser();
    }

    public List<EventActionCount> getTopActionsInLastXMinutes(int minutes) {
        return eventRepository.getTopActionsInLastXMinutes(minutes);
    }

    public void bulkInsertEvents(List<Event> events) {
        eventRepository.bulkInsertEvents(events);
    }


    // Postgres specific methods

    public void logEventPostgres(Event event) {
        postgresEventRepository.logEvent(event);
    }

    public List<Event> getAllEventsPostgres() {
        return postgresEventRepository.getAllEvents();
    }

    public int getTotalEventCountPostgres() {
        return postgresEventRepository.getTotalEventCount();
    }

    public List<EventCountPerUser> getEventCountPerUserPostgres() {
        return postgresEventRepository.getEventCountPerUser();
    }

    public List<EventActionCount> getTopActionsInLastXMinutesPostgres(int minutes) {
        return postgresEventRepository.getTopActionsInLastXMinutes(minutes);
    }

    public void bulkInsertEventsPostgres(List<Event> events) {
        postgresEventRepository.bulkInsertEvents(events);
    }


}
