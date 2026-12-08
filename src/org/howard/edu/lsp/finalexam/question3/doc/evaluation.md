# Question 3 - Part A: Object-Oriented Design Evaluation

## 1. Violation of the Single Responsibility Principle

The ReservationProcessor class has too many responsibilities. Its processReservation() method determines hourly rates, calculates discounts, calculates reservation costs, displays confirmation information, writes reservation records to a file, sends confirmation messages, and records the processing time.

These responsibilities represent different concerns that should be handled by separate classes. For example, changing the reservation storage mechanism should not require modifying the same class responsible for calculating reservation costs.

## 2. Poor Encapsulation

All six instance variables in ReservationProcessor are declared public, including requesterName, requesterEmail, facilityName, facilityType, requesterType, and hours.

This exposes the internal state of the object directly to other classes. External code can modify reservation information without interacting with a controlled public interface.

A better design would use private instance variables and appropriate constructors and accessor methods.

## 3. Violation of the Open-Closed Principle

The processReservation() method uses conditional statements to determine hourly rates based on facilityType and discounts based on requesterType.

If Howard University introduces a new facility type or requester category, the existing method must be modified.

The design should instead support extension through abstractions and polymorphism, allowing new pricing and discount behaviors to be introduced independently.

## 4. Tight Coupling

ReservationProcessor is tightly coupled to specific implementation details.

For example, it directly creates a FileWriter to store reservation records in reservations.txt. It also directly uses System.out.println() to display confirmations and represent notifications.

If the university replaces text-file storage with a database or introduces another notification mechanism, ReservationProcessor must be modified.

Depending on abstractions instead of concrete implementation details would reduce this coupling.

## 5. Low Cohesion

The responsibilities within ReservationProcessor are not sufficiently focused on a single purpose.

Pricing, persistence, notification, and presentation are combined in one class and one method.

Separating these responsibilities into specialized classes would improve cohesion because each class would contain closely related data and behavior.

## 6. Inadequate Use of Object-Oriented Abstraction

The existing design represents facilities and requester categories using strings rather than dedicated objects or behavioral abstractions.

Classrooms, conference rooms, and auditoriums have different hourly rates, but these differences are handled through conditional statements instead of polymorphism.

The same problem occurs with student and faculty discounts.

Introducing pricing and discount abstractions would allow the application to delegate these behaviors to appropriate objects.
