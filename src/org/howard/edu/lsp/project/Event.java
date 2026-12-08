package org.howard.edu.lsp.project;

import java.time.LocalDateTime;

/**
 * Represents a university-sponsored event.
 * Stores event information, capacity, and status.
 */
public class Event {

    private final String eventId;
    private String name;
    private String description;
    private String location;
    private LocalDateTime dateTime;
    private int maxCapacity;
    private EventStatus status;

    /**
     * Constructs a new event with an OPEN status.
     *
     * @param eventId unique event identifier
     * @param name name of the event
     * @param description description of the event
     * @param location location of the event
     * @param dateTime scheduled date and time
     * @param maxCapacity maximum number of attendees
     */
    public Event(String eventId, String name,
                 String description, String location,
                 LocalDateTime dateTime, int maxCapacity) {
        this.eventId = eventId;
        this.name = name;
        this.description = description;
        this.location = location;
        this.dateTime = dateTime;
        this.maxCapacity = maxCapacity;
        this.status = EventStatus.OPEN;
    }

    /**
     * @return the unique event identifier
     */
    public String getEventId() {
        return eventId;
    }

    /**
     * @return the event name
     */
    public String getName() {
        return name;
    }

    /**
     * @return the event description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @return the event location
     */
    public String getLocation() {
        return location;
    }

    /**
     * @return the scheduled date and time
     */
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    /**
     * @return the maximum attendee capacity
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /**
     * @return the current event status
     */
    public EventStatus getStatus() {
        return status;
    }

    /**
     * Updates the event name.
     *
     * @param name the new event name
     */
    void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the event description.
     *
     * @param description the new description
     */
    void setDescription(String description) {
        this.description = description;
    }

    /**
     * Updates the event location.
     *
     * @param location the new location
     */
    void setLocation(String location) {
        this.location = location;
    }

    /**
     * Updates the scheduled date and time.
     *
     * @param dateTime the new date and time
     */
    void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    /**
     * Updates the maximum attendee capacity.
     *
     * @param maxCapacity the new maximum capacity
     */
    void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    /**
     * Updates the event status.
     *
     * @param status the new event status
     */
    void setStatus(EventStatus status) {
        this.status = status;
    }
}