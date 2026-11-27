# OPD Mini Module

A compact outpatient department demo built with Java 17, Spring Boot, Spring Data JPA, PostgreSQL, and plain HTML/CSS/JavaScript. The browser calls the REST API; controllers validate requests, services apply the workflow rules, and repositories persist entities. The UI is served by the same Spring Boot process on port 8080.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer
- PostgreSQL running on localhost, port 5432

## Set up PostgreSQL

Create the database as a PostgreSQL user with permission to create databases:

```sql
CREATE DATABASE opd_db;
```

Set the matching PostgreSQL password in `src/main/resources/application.properties` (`spring.datasource.password`). The starter value is `your_password`. The application creates or updates tables at startup and seeds three doctors. Repeated starts do not duplicate the seeded doctors.

## Run the application

From this project directory:

```bash
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). Use Patients to register people, Appointments to book a slot and open a booked visit, and Consultation to record vitals and review history.

## API examples

The API uses JSON under `/api`. Replace IDs with values returned by the API.

Register a patient:

```bash
curl -X POST http://localhost:8080/api/patients -H "Content-Type: application/json" -d '{"name":"Ravi Shah","gender":"MALE","age":34,"phone":"9876543210"}'
```

List patients, or search by name/phone:

```bash
curl "http://localhost:8080/api/patients"
curl "http://localhost:8080/api/patients?search=Ravi"
```

List seeded doctors:

```bash
curl "http://localhost:8080/api/doctors"
```

Book an appointment (use a future local date and time):

```bash
curl -X POST http://localhost:8080/api/appointments -H "Content-Type: application/json" -d '{"patientId":1,"doctorId":1,"appointmentTime":"2026-12-01T10:30:00"}'
```

List today's appointments:

```bash
curl "http://localhost:8080/api/appointments/today"
```

Complete a consultation:

```bash
curl -X POST http://localhost:8080/api/appointments/1/consultation -H "Content-Type: application/json" -d '{"bloodPressure":"120/80","temperature":98.6,"notes":"Mild fever; advised rest and fluids."}'
```

List a patient's completed consultation history:

```bash
curl "http://localhost:8080/api/patients/1/consultations"
```

Errors use `{ "timestamp": "...", "status": 409, "message": "..." }`. Validation failures return 400, missing records return 404, and business conflicts return 409.

## Explain to the reviewer

- **Functional flow:** register a patient; book a patient with a doctor; record blood pressure, temperature, and notes; then see the completed visit in patient history.
- **Booking code flow:** `appointments.js` sends JSON to `AppointmentController`; `AppointmentService` loads the patient and doctor, checks the time and doctor slot, saves the booking, and maps it to a response DTO.
- **Completion flow:** `ConsultationService` checks that the appointment is still `BOOKED`, saves the consultation, and changes the appointment to `COMPLETED` in one transaction.
- **Why the layers and DTOs:** each layer has one job, and request/response records keep database entities out of the API.
- **Why a separate consultation:** an appointment represents a planned slot; a consultation represents what happened in the room.
- **Demo limitation:** `ddl-auto=update` keeps local setup short. A production deployment should use database migrations.
