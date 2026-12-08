package org.howard.edu.lsp.project;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the functionality and business rules of the
 * Howard University Event Registration System.
 */
public class EventRegistrationSystemTest {

    private EventRegistrationSystem system;
    private LocalDateTime futureDate;

    /**
     * Initializes a fresh system before each test.
     */
    @BeforeEach
    public void setUp() {
        system = new EventRegistrationSystem();
        futureDate = LocalDateTime.now().plusDays(10);
    }

    /**
     * Creates a sample event for testing.
     *
     * @return the sample event
     */
    private Event sampleEvent() {
        return system.createEvent(
                "E1", "Technology Workshop",
                "Java Programming Workshop",
                "Howard University",
                futureDate, 2);
    }

    /**
     * Creates a sample attendee for testing.
     *
     * @return the sample attendee
     */
    private Attendee sampleAttendee() {
        return system.createAttendee(
                "A1", "John", "Smith",
                "john@example.com");
    }

    // EVENT CREATION AND RETRIEVAL

    /** Tests successful event creation. */
    @Test
    public void testCreateEvent() {
        Event event = sampleEvent();

        assertEquals("E1", event.getEventId());
        assertEquals("Technology Workshop", event.getName());
        assertEquals("Java Programming Workshop",
                event.getDescription());
        assertEquals("Howard University", event.getLocation());
        assertEquals(futureDate, event.getDateTime());
        assertEquals(2, event.getMaxCapacity());
    }

    /** Tests the default event status. */
    @Test
    public void testDefaultEventStatus() {
        assertEquals(EventStatus.OPEN,
                sampleEvent().getStatus());
    }

    /** Tests retrieving an existing event. */
    @Test
    public void testGetEvent() {
        Event event = sampleEvent();
        assertSame(event, system.getEvent("E1"));
    }

    /** Tests retrieving a nonexistent event. */
    @Test
    public void testEventNotFound() {
        assertThrows(EventNotFoundException.class,
                () -> system.getEvent("E99"));
    }

    /** Tests duplicate event identifier prevention. */
    @Test
    public void testDuplicateEventId() {
        sampleEvent();

        assertThrows(DuplicateIdException.class,
                () -> sampleEvent());
    }

    /** Tests rejection of zero event capacity. */
    @Test
    public void testZeroCapacity() {
        assertThrows(InvalidEventOperationException.class,
                () -> system.createEvent(
                        "E1", "Event", "Description",
                        "Campus", futureDate, 0));
    }

    /** Tests rejection of negative event capacity. */
    @Test
    public void testNegativeCapacity() {
        assertThrows(InvalidEventOperationException.class,
                () -> system.createEvent(
                        "E1", "Event", "Description",
                        "Campus", futureDate, -5));
    }

    /** Tests rejection of a missing event date. */
    @Test
    public void testNullEventDate() {
        assertThrows(InvalidEventOperationException.class,
                () -> system.createEvent(
                        "E1", "Event", "Description",
                        "Campus", null, 10));
    }

    // EVENT MODIFICATION

    /** Tests successful event modification. */
    @Test
    public void testUpdateEvent() {
        Event event = sampleEvent();
        LocalDateTime newDate = futureDate.plusDays(1);

        system.updateEvent("E1", "Updated Event",
                "New Description", "New Location",
                newDate, 20);

        assertEquals("Updated Event", event.getName());
        assertEquals("New Description", event.getDescription());
        assertEquals("New Location", event.getLocation());
        assertEquals(newDate, event.getDateTime());
        assertEquals(20, event.getMaxCapacity());
    }

    /** Tests rejection of modifications to past events. */
    @Test
    public void testUpdatePastEvent() {
        system.createEvent("E1", "Past Event",
                "Description", "Campus",
                LocalDateTime.now().minusDays(1), 10);

        assertThrows(InvalidEventOperationException.class,
                () -> system.updateEvent(
                        "E1", "Updated", "Description",
                        "Campus", futureDate, 10));
    }

    /** Tests rejection of invalid updated capacity. */
    @Test
    public void testUpdateInvalidCapacity() {
        sampleEvent();

        assertThrows(InvalidEventOperationException.class,
                () -> system.updateEvent(
                        "E1", "Updated", "Description",
                        "Campus", futureDate, 0));
    }

    /** Tests that capacity cannot drop below registrations. */
    @Test
    public void testCapacityBelowRegistrations() {
        Event event = sampleEvent();
        sampleAttendee();

        system.createAttendee(
                "A2", "Jane", "Doe", "jane@example.com");

        system.registerAttendee("A1", "E1");
        system.registerAttendee("A2", "E1");

        assertThrows(InvalidEventOperationException.class,
                () -> system.updateEvent(
                        "E1", "Updated", "Description",
                        "Campus", futureDate, 1));

        assertEquals(2, event.getMaxCapacity());
    }

    // EVENT STATUS

    /** Tests closing an event. */
    @Test
    public void testCloseEvent() {
        Event event = sampleEvent();
        system.closeEvent("E1");

        assertEquals(EventStatus.CLOSED,
                event.getStatus());
    }

    /** Tests canceling an event. */
    @Test
    public void testCancelEvent() {
        Event event = sampleEvent();
        system.cancelEvent("E1");

        assertEquals(EventStatus.CANCELED,
                event.getStatus());
    }

    /** Tests rejection of closing a canceled event. */
    @Test
    public void testCloseCanceledEvent() {
        sampleEvent();
        system.cancelEvent("E1");

        assertThrows(InvalidEventOperationException.class,
                () -> system.closeEvent("E1"));
    }

    /** Tests closing a nonexistent event. */
    @Test
    public void testCloseMissingEvent() {
        assertThrows(EventNotFoundException.class,
                () -> system.closeEvent("E99"));
    }

    /** Tests canceling a nonexistent event. */
    @Test
    public void testCancelMissingEvent() {
        assertThrows(EventNotFoundException.class,
                () -> system.cancelEvent("E99"));
    }

    // ATTENDEE MANAGEMENT

    /** Tests successful attendee creation. */
    @Test
    public void testCreateAttendee() {
        Attendee attendee = sampleAttendee();

        assertEquals("A1", attendee.getAttendeeId());
        assertEquals("John", attendee.getFirstName());
        assertEquals("Smith", attendee.getLastName());
        assertEquals("john@example.com", attendee.getEmail());
    }

    /** Tests retrieving an existing attendee. */
    @Test
    public void testGetAttendee() {
        Attendee attendee = sampleAttendee();

        assertSame(attendee, system.getAttendee("A1"));
    }

    /** Tests duplicate attendee identifier prevention. */
    @Test
    public void testDuplicateAttendee() {
        sampleAttendee();

        assertThrows(DuplicateIdException.class,
                () -> sampleAttendee());
    }

    /** Tests retrieving a nonexistent attendee. */
    @Test
    public void testAttendeeNotFound() {
        assertThrows(AttendeeNotFoundException.class,
                () -> system.getAttendee("A99"));
    }

    // REGISTRATION MANAGEMENT

    /** Tests successful attendee registration. */
    @Test
    public void testRegisterAttendee() {
        Event event = sampleEvent();
        Attendee attendee = sampleAttendee();

        Registration registration =
                system.registerAttendee("A1", "E1");

        assertNotNull(registration.getRegistrationId());
        assertNotNull(registration.getTimestamp());
        assertSame(attendee, registration.getAttendee());
        assertSame(event, registration.getEvent());
    }

    /** Tests the default registration status. */
    @Test
    public void testActiveRegistrationStatus() {
        sampleEvent();
        sampleAttendee();

        Registration registration =
                system.registerAttendee("A1", "E1");

        assertEquals(RegistrationStatus.ACTIVE,
                registration.getStatus());
    }

    /** Tests duplicate registration prevention. */
    @Test
    public void testDuplicateRegistration() {
        sampleEvent();
        sampleAttendee();

        system.registerAttendee("A1", "E1");

        assertThrows(RegistrationException.class,
                () -> system.registerAttendee("A1", "E1"));
    }

    /** Tests registering a nonexistent attendee. */
    @Test
    public void testRegisterMissingAttendee() {
        sampleEvent();

        assertThrows(AttendeeNotFoundException.class,
                () -> system.registerAttendee("A99", "E1"));
    }

    /** Tests registering for a nonexistent event. */
    @Test
    public void testRegisterMissingEvent() {
        sampleAttendee();

        assertThrows(EventNotFoundException.class,
                () -> system.registerAttendee("A1", "E99"));
    }

    /** Tests registration for a closed event. */
    @Test
    public void testRegisterClosedEvent() {
        sampleEvent();
        sampleAttendee();
        system.closeEvent("E1");

        assertThrows(RegistrationException.class,
                () -> system.registerAttendee("A1", "E1"));
    }

    /** Tests registration for a canceled event. */
    @Test
    public void testRegisterCanceledEvent() {
        sampleEvent();
        sampleAttendee();
        system.cancelEvent("E1");

        assertThrows(RegistrationException.class,
                () -> system.registerAttendee("A1", "E1"));
    }

    /** Tests maximum event capacity enforcement. */
    @Test
    public void testEventCapacityExceeded() {
        sampleEvent();
        sampleAttendee();

        system.createAttendee(
                "A2", "Jane", "Doe", "jane@example.com");

        system.createAttendee(
                "A3", "Alex", "Jones", "alex@example.com");

        system.registerAttendee("A1", "E1");
        system.registerAttendee("A2", "E1");

        assertThrows(RegistrationException.class,
                () -> system.registerAttendee("A3", "E1"));

        assertEquals(2,
                system.getAttendeesForEvent("E1").size());
    }

    /** Tests successful registration at exact capacity. */
    @Test
    public void testExactCapacity() {
        sampleEvent();
        sampleAttendee();

        system.createAttendee(
                "A2", "Jane", "Doe", "jane@example.com");

        system.registerAttendee("A1", "E1");
        system.registerAttendee("A2", "E1");

        assertEquals(2,
                system.getAttendeesForEvent("E1").size());
    }

    // REGISTRATION CANCELLATION

    /** Tests successful registration cancellation. */
    @Test
    public void testCancelRegistration() {
        sampleEvent();
        sampleAttendee();

        Registration registration =
                system.registerAttendee("A1", "E1");

        system.cancelRegistration(
                registration.getRegistrationId());

        assertEquals(RegistrationStatus.CANCELED,
                registration.getStatus());
    }

    /** Tests canceling a nonexistent registration. */
    @Test
    public void testCancelMissingRegistration() {
        assertThrows(RegistrationException.class,
                () -> system.cancelRegistration("R99"));
    }

    /** Tests cancellation of an already canceled registration. */
    @Test
    public void testDoubleCancellation() {
        sampleEvent();
        sampleAttendee();

        Registration registration =
                system.registerAttendee("A1", "E1");

        system.cancelRegistration(
                registration.getRegistrationId());

        assertThrows(RegistrationException.class,
                () -> system.cancelRegistration(
                        registration.getRegistrationId()));
    }

    /** Tests that cancellation makes capacity available. */
    @Test
    public void testCancellationFreesCapacity() {
        system.createEvent("E1", "Workshop",
                "Description", "Campus", futureDate, 1);

        sampleAttendee();

        system.createAttendee(
                "A2", "Jane", "Doe", "jane@example.com");

        Registration first =
                system.registerAttendee("A1", "E1");

        system.cancelRegistration(first.getRegistrationId());

        Registration second =
                system.registerAttendee("A2", "E1");

        assertEquals(RegistrationStatus.ACTIVE,
                second.getStatus());

        assertEquals(1,
                system.getAttendeesForEvent("E1").size());
    }

    // EVENT AND ATTENDEE QUERIES

    /** Tests retrieving attendees registered for an event. */
    @Test
    public void testGetAttendeesForEvent() {
        sampleEvent();
        Attendee attendee = sampleAttendee();

        system.registerAttendee("A1", "E1");

        List<Attendee> result =
                system.getAttendeesForEvent("E1");

        assertEquals(1, result.size());
        assertTrue(result.contains(attendee));
    }

    /** Tests retrieving events registered by an attendee. */
    @Test
    public void testGetEventsForAttendee() {
        Event event = sampleEvent();
        sampleAttendee();

        system.registerAttendee("A1", "E1");

        List<Event> result =
                system.getEventsForAttendee("A1");

        assertEquals(1, result.size());
        assertTrue(result.contains(event));
    }

    /** Tests an event without any registrations. */
    @Test
    public void testEventWithNoAttendees() {
        sampleEvent();

        assertTrue(
                system.getAttendeesForEvent("E1").isEmpty());
    }

    /** Tests an attendee without any registrations. */
    @Test
    public void testAttendeeWithNoEvents() {
        sampleAttendee();

        assertTrue(
                system.getEventsForAttendee("A1").isEmpty());
    }

    /** Tests that canceled registrations are excluded. */
    @Test
    public void testCanceledRegistrationExcluded() {
        sampleEvent();
        sampleAttendee();

        Registration registration =
                system.registerAttendee("A1", "E1");

        system.cancelRegistration(
                registration.getRegistrationId());

        assertTrue(
                system.getAttendeesForEvent("E1").isEmpty());

        assertTrue(
                system.getEventsForAttendee("A1").isEmpty());
    }

    /** Tests registering for multiple different events. */
    @Test
    public void testMultipleEventRegistrations() {
        Event first = sampleEvent();
        sampleAttendee();

        Event second = system.createEvent(
                "E2", "Career Fair", "Networking",
                "Campus", futureDate, 20);

        system.registerAttendee("A1", "E1");
        system.registerAttendee("A1", "E2");

        List<Event> result =
                system.getEventsForAttendee("A1");

        assertEquals(2, result.size());
        assertTrue(result.contains(first));
        assertTrue(result.contains(second));
    }
}