package com.evaluacion.model;

import java.sql.Date;

public class Event {
    private int id;
    private int studentId;
    private String title;
    private String description;
    private Date eventDate;
    private String eventType;

    public Event() {}

    public Event(int id, int studentId, String title, String description, Date eventDate, String eventType) {
        this.id = id;
        this.studentId = studentId;
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
        this.eventType = eventType;
    }

    public Event(int studentId, String title, String description, Date eventDate, String eventType) {
        this.studentId = studentId;
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
        this.eventType = eventType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", studentId=" + studentId +
                ", title='" + title + '\'' +
                ", eventDate=" + eventDate +
                ", eventType='" + eventType + '\'' +
                '}';
    }
}
