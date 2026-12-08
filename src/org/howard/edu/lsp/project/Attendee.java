package org.howard.edu.lsp.project;

/**
 * Represents an attendee eligible to participate
 * in university-sponsored events.
 */
public class Attendee {

    private final String attendeeId;
    private final String firstName;
    private final String lastName;
    private final String email;

    /**
     * Constructs a new attendee.
     *
     * @param attendeeId unique attendee identifier
     * @param firstName attendee's first name
     * @param lastName attendee's last name
     * @param email attendee's email address
     */
    public Attendee(String attendeeId, String firstName,
                    String lastName, String email) {
        this.attendeeId = attendeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    /**
     * @return the unique attendee identifier
     */
    public String getAttendeeId() {
        return attendeeId;
    }

    /**
     * @return the attendee's first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * @return the attendee's last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * @return the attendee's email address
     */
    public String getEmail() {
        return email;
    }
}