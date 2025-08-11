package com.example.clickhouseanalytics.controller;

import com.example.clickhouseanalytics.dto.EventActionCount;
import com.example.clickhouseanalytics.dto.EventCountPerUser;
import com.example.clickhouseanalytics.model.Event;
import com.example.clickhouseanalytics.service.EventService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/eventsPostgres")
public class PostgresEventController {
    @Autowired
    private EventService eventService;

    @PostMapping("/logEvent")
    public String logEvent(@RequestBody Event event) {
        eventService.logEventPostgres(event);
        return "Event logged successfully";
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEventsPostgres();
    }

    @GetMapping("/count")
    public Map<String, Integer> getTotalEventCount() {
        int total = eventService.getTotalEventCountPostgres();
        return Map.of("totalEvents", total);
    }

    @GetMapping("/perUser")
    public List<EventCountPerUser> getEventCountPerUser() {
        return eventService.getEventCountPerUserPostgres();
    }

    @GetMapping("/topActions")
    public List<EventActionCount> getTopActions(@RequestParam int minutes) {
        return eventService.getTopActionsInLastXMinutesPostgres(minutes);
    }

    @PostMapping("/uploadJson")
    public ResponseEntity<String> uploadJsonFile(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty.");
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            List<Event> events = mapper.readValue(file.getInputStream(), new TypeReference<List<Event>>() {
            });

            eventService.bulkInsertEventsPostgres(events);
            return ResponseEntity.ok("Events from JSON uploaded and saved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to process JSON file.");
        }
    }


}
