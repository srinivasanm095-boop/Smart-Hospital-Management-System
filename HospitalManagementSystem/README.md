# Smart Hospital Appointment & Patient Management System

A starter full-stack project based on the supplied project brief.

## Technology
- Java 17, Spring Boot 3.4, Spring Web, Spring Data JPA, Hibernate
- MySQL
- HTML, CSS, JavaScript
- Maven, Postman

## Run backend
1. Install JDK 17, Maven and MySQL.
2. Create a MySQL user/database, then edit `src/main/resources/application.properties` and set your MySQL password.
3. From this folder run: `mvn spring-boot:run`
4. Backend runs at `http://localhost:8080`.

Hibernate creates/updates tables automatically (`ddl-auto=update`). `database/schema.sql` contains sample inserts. Run the sample inserts only after the application has created the tables.

## Run frontend
Open `frontend/index.html` in a browser while the backend is running. If browser file restrictions apply, run a local static server in the `frontend` folder, for example `python -m http.server 5500`, then open `http://localhost:5500`.

## API
All routes use `/api`. CRUD and the search/filter endpoints in the project brief are implemented. Import `postman/HospitalManagement.postman_collection.json` into Postman.

## Important notes
- This is an educational starter implementation, not a production hospital system.
- Configure authentication/authorization for ADMIN, RECEPTIONIST, DOCTOR and PATIENT before real deployment.
- Protect medical data, add audit logs, input validation, secure password handling, backups and HTTPS.
- Medical record/payment endpoints currently provide basic CRUD; add stricter role checks and payment-provider integration before production.
- For doctors, include a valid `departmentId`; for appointments, provide valid `patientId` and `doctorId` references.
