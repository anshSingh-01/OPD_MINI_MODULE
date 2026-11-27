# OPD Mini Module Architecture

## Purpose

This project demonstrates patient registration, appointment booking, and consultation completion in a small outpatient department workflow. It uses Java 17, Spring Boot 3.5, Spring Data JPA, PostgreSQL, and static HTML/CSS/JavaScript served by the same Spring Boot application.

## Request flow

The browser calls JSON endpoints under `/api`. A controller handles HTTP input and validation, a service applies business rules inside transactions, a repository performs persistence through JPA, and a DTO returns the response. Controllers never expose entities.

## Main data relationships

- A patient can have many appointments.
- A doctor can have many appointments.
- Each appointment has one patient and one doctor, both loaded lazily.
- An appointment may have one consultation. Completing it creates the consultation and changes the appointment from `BOOKED` to `COMPLETED` atomically.
- Doctors are seeded from `data.sql`; there is no doctor maintenance screen.

## Rules

- Patient phone numbers are unique and contain exactly 10 digits. Names are required and limited to 100 characters. Gender must be `MALE`, `FEMALE`, or `OTHER`. Age is 0 through 120.
- Appointment time cannot be in the past. A doctor cannot have two appointments at the same time.
- A consultation can only be recorded for a `BOOKED` appointment. Blood pressure and temperature are required; notes are optional and limited to 1000 characters.
- Today's appointments use the server's local date and are returned in time order.

## Project packages

- `controller`: REST endpoints and HTTP validation.
- `service`: business rules and transaction boundaries.
- `repository`: Spring Data JPA interfaces.
- `entity`: database mapped classes and enums.
- `dto`: request and response records.
- `exception`: domain exceptions and one consistent API error body.
- `src/main/resources/static`: the home, patient, appointment, and consultation screens.

## Deliberate scope

This is a review-sized demonstration. It has no authentication, pagination, migrations, Docker setup, or JavaScript framework. `ddl-auto=update` keeps setup short; a production application should use database migrations.
