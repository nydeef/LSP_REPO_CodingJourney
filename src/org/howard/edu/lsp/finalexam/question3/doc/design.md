# Question 3 - Part B: Proposed Design Using CRC Cards

## CRC Card 1

Class: Reservation

Responsibilities:
- Store requester name and email.
- Store the selected facility and requester category.
- Store the reservation duration.
- Encapsulate reservation information using private fields.
- Provide controlled access to reservation information.

Collaborators:
- Facility
- DiscountPolicy

## CRC Card 2

Class: Facility (Interface)

Responsibilities:
- Define a common abstraction for university facilities.
- Provide access to the facility name.
- Define a method for obtaining the hourly reservation rate.

Collaborators:
- Reservation
- ReservationCostCalculator

## CRC Card 3

Class: Classroom

Responsibilities:
- Implement the Facility interface.
- Represent a classroom and its name.
- Provide the hourly rate of $50.0.

Collaborators:
- Facility

## CRC Card 4

Class: ConferenceRoom

Responsibilities:
- Implement the Facility interface.
- Represent a conference room and its name.
- Provide the hourly rate of $100.0.

Collaborators:
- Facility

## CRC Card 5

Class: Auditorium

Responsibilities:
- Implement the Facility interface.
- Represent an auditorium and its name.
- Provide the hourly rate of $250.0.

Collaborators:
- Facility

## CRC Card 6

Class: DiscountPolicy (Interface)

Responsibilities:
- Define a common operation for applying requester discounts.
- Allow different discount behaviors to be used interchangeably.

Collaborators:
- Reservation
- ReservationCostCalculator

## CRC Card 7

Class: StudentDiscount

Responsibilities:
- Implement the DiscountPolicy interface.
- Apply a 50 percent discount to the reservation cost.
- Return the discounted total.

Collaborators:
- DiscountPolicy

## CRC Card 8

Class: FacultyDiscount

Responsibilities:
- Implement the DiscountPolicy interface.
- Apply a 25 percent discount to the reservation cost.
- Return the discounted total.

Collaborators:
- DiscountPolicy

## CRC Card 9

Class: StandardDiscount

Responsibilities:
- Implement the DiscountPolicy interface.
- Preserve the original cost for requesters who are not eligible for a student or faculty discount.

Collaborators:
- DiscountPolicy

## CRC Card 10

Class: ReservationCostCalculator

Responsibilities:
- Obtain the hourly rate from the selected Facility object.
- Calculate the base cost by multiplying the hourly rate by the reservation duration.
- Apply the selected DiscountPolicy.
- Return the final reservation cost.

Collaborators:
- Reservation
- Facility
- DiscountPolicy

## CRC Card 11

Class: ReservationRepository (Interface)

Responsibilities:
- Define a common operation for saving reservation records.
- Abstract the details of reservation persistence.

Collaborators:
- Reservation
- ReservationProcessor

## CRC Card 12

Class: FileReservationRepository

Responsibilities:
- Implement the ReservationRepository interface.
- Append reservation records to reservations.txt.
- Preserve the original record format containing requester name, facility name, hours, and total cost.
- Handle file-related exceptions.

Collaborators:
- ReservationRepository
- Reservation

## CRC Card 13

Class: NotificationService (Interface)

Responsibilities:
- Define an operation for sending reservation confirmations.
- Abstract the notification mechanism from reservation processing.

Collaborators:
- Reservation
- ReservationProcessor

## CRC Card 14

Class: ConsoleNotificationService

Responsibilities:
- Implement the NotificationService interface.
- Display the original confirmation notification message using the requester email.
- Preserve the simulated notification behavior of the original implementation.

Collaborators:
- NotificationService
- Reservation

## CRC Card 15

Class: ReservationConfirmation

Responsibilities:
- Display reservation confirmation information.
- Display requester name, facility name, hours, and total reservation cost.
- Preserve the original confirmation output format.
- Display the reservation processing timestamp.

Collaborators:
- Reservation
- ReservationProcessor

## CRC Card 16

Class: ReservationProcessor

Responsibilities:
- Coordinate the reservation-processing workflow.
- Delegate cost calculation to ReservationCostCalculator.
- Delegate confirmation output to ReservationConfirmation.
- Delegate record storage to ReservationRepository.
- Delegate confirmation notifications to NotificationService.
- Coordinate the processing timestamp output.
- Depend on injected collaborators rather than directly creating storage and notification implementations.

Collaborators:
- Reservation
- ReservationCostCalculator
- ReservationRepository
- NotificationService
- ReservationConfirmation

## Proposed Workflow

1. Client code creates the appropriate Facility and DiscountPolicy objects.
2. Client code creates a Reservation containing the reservation information.
3. ReservationProcessor receives the Reservation.
4. ReservationCostCalculator determines the final reservation cost.
5. ReservationConfirmation displays the confirmation information.
6. ReservationRepository saves the reservation record.
7. NotificationService displays the confirmation notification.
8. ReservationConfirmation displays the processing timestamp.

The client rejects unsupported facility types with an IllegalArgumentException and uses StandardDiscount for requester categories other than student or faculty.

This design preserves the existing application behavior while distributing responsibilities among specialized objects.
