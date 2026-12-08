package org.howard.edu.lsp.project;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Manages university events, attendees, and registrations.
 * Enforces event registration business rules.
 */
public class EventRegistrationSystem {

    private final Map<String, Event> events;
    private final Map<String, Attendee> attendees;
    private final Map<String, Registration> registrations;

    /**
     * Constructs an empty event registration system.
     */
    public EventRegistrationSystem() {
        events = new HashMap<>();
        attendees = new HashMap<>();
        registrations = new HashMap<>();
    }

    /**
     * Creates and stores a new event.
     *
     * @param eventId unique event identifier
     * @param name event name
     * @param description event description
     * @param location event location
     * @param dateTime scheduled date and time
     * @param maxCapacity maximum attendee capacity
     * @return the newly created event
     */
    public Event createEvent(String eventId, String name,
                             String description, String location,
                             LocalDateTime dateTime, int maxCapacity) {

        if (events.containsKey(eventId)) {
            throw new DuplicateIdException(
                    "Event ID already exists: " + eventId);
        }

        if (maxCapacity <= 0 || dateTime == null) {
            throw new InvalidEventOperationException(
                    "Invalid event capacity or date.");
        }

        Event event = new Event(eventId, name, description,
                location, dateTime, maxCapacity);

        events.put(eventId, event);
        return event;
    }

    /**
     * Retrieves an event by its identifier.
     *
     * @param eventId event identifier
     * @return the requested event
     */
    public Event getEvent(String eventId) {
        Event event = events.get(eventId);

        if (event == null) {
            throw new EventNotFoundException(
                    "Event not found: " + eventId);
        }

        return event;
    }

    /**
     * Updates an event before its scheduled date.
     *
     * @param eventId event identifier
     * @param name updated name
     * @param description updated description
     * @param location updated location
     * @param dateTime updated date and time
     * @param maxCapacity updated capacity
     */
    public void updateEvent(String eventId, String name,
                            String description, String location,
                            LocalDateTime dateTime, int maxCapacity) {

        Event event = getEvent(eventId);

        if (!LocalDateTime.now().isBefore(event.getDateTime())) {
            throw new InvalidEventOperationException(
                    "Cannot modify an event that has already started.");
        }

        if (maxCapacity <= 0 || dateTime == null) {
            throw new InvalidEventOperationException(
                    "Invalid event capacity or date.");
        }

        if (maxCapacity < countActiveRegistrations(eventId)) {
            throw new InvalidEventOperationException(
                    "Capacity cannot be lower than active registrations.");
        }

        event.setName(name);
        event.setDescription(description);
        event.setLocation(location);
        event.setDateTime(dateTime);
        event.setMaxCapacity(maxCapacity);
    }

    /**
     * Closes an event to prevent additional registrations.
     *
     * @param eventId event identifier
     */
    public void closeEvent(String eventId) {
        Event event = getEvent(eventId);

        if (event.getStatus() == EventStatus.CANCELED) {
            throw new InvalidEventOperationException(
                    "Cannot close a canceled event.");
        }

        event.setStatus(EventStatus.CLOSED);
    }

    /**
     * Cancels an event and prevents new registrations.
     *
     * @param eventId event identifier
     */
    public void cancelEvent(String eventId) {
        Event event = getEvent(eventId);
        event.setStatus(EventStatus.CANCELED);
    }

    /**
     * Creates and stores a new attendee.
     *
     * @param attendeeId unique attendee identifier
     * @param firstName attendee's first name
     * @param lastName attendee's last name
     * @param email attendee's email address
     * @return the newly created attendee
     */
    public Attendee createAttendee(String attendeeId,
                                   String firstName,
                                   String lastName,
                                   String email) {

        if (attendees.containsKey(attendeeId)) {
            throw new DuplicateIdException(
                    "Attendee ID already exists: " + attendeeId);
        }

        Attendee attendee = new Attendee(
                attendeeId, firstName, lastName, email);

        attendees.put(attendeeId, attendee);
        return attendee;
    }

    /**
     * Retrieves an attendee by identifier.
     *
     * @param attendeeId attendee identifier
     * @return the requested attendee
     */
    public Attendee getAttendee(String attendeeId) {
        Attendee attendee = attendees.get(attendeeId);

        if (attendee == null) {
            throw new AttendeeNotFoundException(
                    "Attendee not found: " + attendeeId);
        }

        return attendee;
    }

    /**
     * Registers an existing attendee for an open event.
     *
     * @param attendeeId attendee identifier
     * @param eventId event identifier
     * @return the newly created registration
     */
    public Registration registerAttendee(String attendeeId,
                                         String eventId) {

        Attendee attendee = getAttendee(attendeeId);
        Event event = getEvent(eventId);

        if (event.getStatus() != EventStatus.OPEN) {
            throw new RegistrationException(
                    "Event is not open for registration.");
        }

        for (Registration registration : registrations.values()) {
            if (registration.getAttendee().getAttendeeId()
                    .equals(attendeeId)
                    && registration.getEvent().getEventId()
                    .equals(eventId)) {

                throw new RegistrationException(
                        "Attendee has already registered for this event.");
            }
        }

        if (countActiveRegistrations(eventId)
                >= event.getMaxCapacity()) {

            throw new RegistrationException(
                    "Event has reached maximum capacity.");
        }

        String registrationId = UUID.randomUUID().toString();

        Registration registration = new Registration(
                registrationId, attendee, event);

        registrations.put(registrationId, registration);

        return registration;
    }

    /**
     * Cancels an existing registration and releases capacity.
     *
     * @param registrationId registration identifier
     */
    public void cancelRegistration(String registrationId) {

        Registration registration = registrations.get(registrationId);

        if (registration == null) {
            throw new RegistrationException(
                    "Registration not found: " + registrationId);
        }

        if (registration.getStatus() == RegistrationStatus.CANCELED) {
            throw new RegistrationException(
                    "Registration is already canceled.");
        }

        registration.cancel();
    }

    /**
     * Retrieves attendees with active registrations for an event.
     *
     * @param eventId event identifier
     * @return list of registered attendees
     */
    public List<Attendee> getAttendeesForEvent(String eventId) {

        getEvent(eventId);

        List<Attendee> result = new ArrayList<>();

        for (Registration registration : registrations.values()) {
            if (registration.getEvent().getEventId().equals(eventId)
                    && registration.getStatus()
                    == RegistrationStatus.ACTIVE) {

                result.add(registration.getAttendee());
            }
        }

        return result;
    }

    /**
     * Retrieves events for which an attendee is actively registered.
     *
     * @param attendeeId attendee identifier
     * @return list of registered events
     */
    public List<Event> getEventsForAttendee(String attendeeId) {

        getAttendee(attendeeId);

        List<Event> result = new ArrayList<>();

        for (Registration registration : registrations.values()) {
            if (registration.getAttendee().getAttendeeId()
                    .equals(attendeeId)
                    && registration.getStatus()
                    == RegistrationStatus.ACTIVE) {

                result.add(registration.getEvent());
            }
        }

        return result;
    }

    /**
     * Counts active registrations for an event.
     *
     * @param eventId event identifier
     * @return number of active registrations
     */
    private int countActiveRegistrations(String eventId) {

        int count = 0;

        for (Registration registration : registrations.values()) {
            if (registration.getEvent().getEventId().equals(eventId)
                    && registration.getStatus()
                    == RegistrationStatus.ACTIVE) {

                count++;
            }
        }

        return count;
    }
}