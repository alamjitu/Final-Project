package com.example.demo.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Event implements Serializable {
    private static final long serialVersionUID = 1L;

    private String eventId;
    private String eventName;
    private String category;
    private String description;
    private LocalDate date;
    private String time;
    private String venue;

    public Event() {
    }

    public Event(String eventId, String eventName, String category, String description,
                 LocalDate date, String time, String venue) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.category = category;
        this.description = description;
        this.date = date;
        this.time = time;
        this.venue = venue;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getName() {
        return eventName;
    }
}
