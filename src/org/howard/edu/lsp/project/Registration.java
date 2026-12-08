package org.howard.edu.lsp.project;

import java.time.LocalDateTime;

/**
 * Represents an attendee's registration
 * for a specific university event.
 */
public class Registration {

    private final String registrationId;
    private final Attendee attendee;
    private final Event event;
    private final LocalDateTime timestamp;
    private RegistrationStatus status;

    /**
     * Constructs a new active registration.
     *
     * @param registrationId unique registration identifier
     * @param attendee attendee registering for the event
     * @param event event being registered for
     */
    public Registration(String registrationId,
                        Attendee attendee, Event event) {
        this.registrationId = registrationId;
        this.attendee = attendee;
        this.event = event;
        this.timestamp = LocalDateTime.now();
        this.status = RegistrationStatus.ACTIVE;
    }

    /**
     * @return the unique registration identifier
     */
    public String getRegistrationId() {
        return registrationId;
    }

    /**
     * @return the registered attendee
     */
    public Attendee getAttendee() {
        return attendee;
    }

    /**
     * @return the associated event
     */
    public Event getEvent() {
        return event;
    }

    /**
     * @return the registration timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * @return the current registration status
     */
    public RegistrationStatus getStatus() {
        return status;
    }

    /**
     * Cancels the registration.
     */
    void cancel() {
        this.status = RegistrationStatus.CANCELED;
    }
}
