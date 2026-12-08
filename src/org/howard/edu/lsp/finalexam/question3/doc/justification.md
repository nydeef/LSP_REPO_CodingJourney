# Question 3 - Part C: Justification of Proposed Design

## Improved Separation of Responsibilities

The proposed design addresses the Single Responsibility Principle violation by distributing the responsibilities of the original ReservationProcessor among specialized classes.

ReservationCostCalculator handles pricing, FileReservationRepository handles persistence, ReservationConfirmation handles presentation, and ConsoleNotificationService handles notifications.

ReservationProcessor now coordinates these operations rather than implementing every responsibility itself.

## Improved Encapsulation

The Reservation class encapsulates reservation information using private instance variables and controlled access methods.

This prevents unrelated classes from directly modifying its internal state and separates reservation data from the processing workflow.

## Improved Extensibility

The Facility and DiscountPolicy interfaces allow different behaviors to be implemented through polymorphism.

Classroom, ConferenceRoom, and Auditorium provide their respective hourly rates through the Facility interface. StudentDiscount, FacultyDiscount, and StandardDiscount provide requester-specific pricing behavior through DiscountPolicy.

If the university introduces additional facilities or requester discounts, new implementations can be created without modifying ReservationCostCalculator or the existing pricing classes. Client code may need to be updated to select the new implementations.

This improves compliance with the Open-Closed Principle.

## Reduced Coupling

ReservationProcessor depends on the ReservationRepository and NotificationService interfaces rather than concrete storage and notification implementations.

For example, if the university transitions from text-file storage to database storage, a DatabaseReservationRepository class could implement ReservationRepository.

Similarly, an EmailNotificationService could implement NotificationService if actual email delivery is introduced in the future.

Neither change would require modifying the core reservation-processing workflow.

## Improved Cohesion and Testability

Each proposed class has a focused set of related responsibilities, resulting in higher cohesion.

The separated responsibilities also make the system easier to test. ReservationCostCalculator could be tested independently of file storage and notification behavior.

Alternative repository and notification implementations could also be supplied during testing without modifying ReservationProcessor.

## Preservation of Existing Functionality

The redesigned application preserves the original hourly rates, student and faculty discounts, standard pricing for other requester categories, confirmation output, file persistence, simulated notifications, and processing timestamps.

The improvement is primarily architectural rather than functional.

Overall, the proposed CRC-based design provides stronger encapsulation, higher cohesion, lower coupling, greater extensibility, and improved maintainability compared to the original ReservationProcessor implementation.
