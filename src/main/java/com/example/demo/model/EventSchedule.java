package com.example.demo.model;

import java.io.Serializable;
import java.time.LocalDate;

public class EventSchedule implements Serializable {
    private static final long serialVersionUID = 1L;

    private String eventId;
    private String eventName;
    private LocalDate date;
    private String time;

    public EventSchedule() {
    }

    public EventSchedule(String eventId, String eventName, LocalDate date, String time) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.date = date;
        this.time = time;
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
}
