package com.example.demo;

public class reviewCulturalEvent {
    private String musicalEvent;
    private String danceEvent;

    public reviewCulturalEvent(String musicalEvent, String danceEvent) {
        this.musicalEvent = musicalEvent;
        this.danceEvent = danceEvent;
    }

    public String getMusicalEvent() {
        return musicalEvent;
    }

    public void setMusicalEvent(String musicalEvent) {
        this.musicalEvent = musicalEvent;
    }

    public String getDanceEvent() {
        return danceEvent;
    }

    public void setDanceEvent(String danceEvent) {
        this.danceEvent = danceEvent;
    }

    @Override
    public String toString() {
        return "reviewCulturalEvent{" +
                "musicalEvent='" + musicalEvent + '\'' +
                ", danceEvent='" + danceEvent + '\'' +
                '}';
    }
}
