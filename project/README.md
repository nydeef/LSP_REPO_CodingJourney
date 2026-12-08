# Howard University Event Registration System

**Student:** Nydeef Taylor  
**Course:** CSCI 363 – Large Scale Programming  
**Project:** Semester Capstone – Option 2

## Project Overview

The Howard University Event Registration System is a Java application designed to manage university-sponsored events, attendees, and event registrations. The application uses object-oriented programming principles to provide a maintainable and organized solution for campus event management.

## Application Features

- Create, retrieve, and update university events.
- Close and cancel events.
- Create and retrieve attendee records.
- Register attendees for available events.
- Cancel registrations and release event capacity.
- Prevent duplicate event and attendee identifiers.
- Prevent duplicate registrations.
- Enforce maximum event capacity.
- Prevent registrations for closed or canceled events.
- Retrieve registered attendees for a selected event.
- Retrieve events for which an attendee is registered.

## Object-Oriented Design

The application uses the following main classes:

- **Event:** Stores event information, capacity, and status.
- **Attendee:** Stores attendee information.
- **Registration:** Represents the relationship between an attendee and an event.
- **EventRegistrationSystem:** Manages application operations and enforces business rules.
- **EventStatus:** Defines valid event statuses.
- **RegistrationStatus:** Defines valid registration statuses.

Custom exceptions are used to handle invalid operations, duplicate identifiers, missing records, and registration errors.

All application data is stored in memory using Java HashMap collections.

## Technologies Used

- Java
- IntelliJ IDEA
- JUnit 5
- Git and GitHub

## How to Run the Application

1. Clone or download the repository from GitHub.
2. Open the repository in IntelliJ IDEA.
3. Configure a Java Development Kit (JDK).
4. Mark the src directory as a Sources Root.
5. Mark the test directory as a Test Sources Root.
6. Ensure JUnit 5 is configured as a project dependency.
7. Navigate to EventRegistrationSystemTest.java in the org.howard.edu.lsp.project test package.
8. Right-click the test class and select Run 'EventRegistrationSystemTest'.

The application does not require a graphical user interface, command-line interface, or driver program. Its functionality is demonstrated through JUnit 5 tests.

## Testing

The project contains 40 JUnit 5 test cases covering:

- Event creation and retrieval
- Event modification
- Event status management
- Attendee management
- Registration management
- Registration cancellation
- Event and attendee queries
- Exception handling
- Capacity limitations and other edge cases

## Cloud Architecture

Amazon Web Services (AWS) was selected as the proposed cloud provider. The proposed architecture includes AWS Elastic Beanstalk, Amazon EC2, Amazon RDS, Amazon Cognito, AWS IAM, AWS Secrets Manager, and Amazon CloudWatch.

Additional information is provided in CloudArchitecture.pdf. Cloud deployment is not implemented as part of this project.

## Current Limitations

The application stores information in memory, so data is not retained after execution ends. Event creation authorization is not currently implemented. The current implementation prevents repeat registrations after cancellation and retains existing registration records when an event is canceled, pending clarification of these requirements.

## Documentation

JavaDocs are included throughout the project to describe class responsibilities, methods, parameters, and return values.
