# Hospital Management System

## Prerequisites
- JDK 17 or above installed
- MySQL Server installed and running
- Apache Tomcat 11.0.0 installed
- Maven installed

## Setup Instructions

### Step 1: Create the Database
1. Open a terminal.
2. Log in to MySQL:
   ```bash
   mysql -u root -p
   ```
3. Run the schema script:
   ```sql
   source /path/to/database/schema.sql;
   ```

### Step 2: Update Database Credentials
Open `src/main/java/com/example/util/DatabaseConnection.java` and update:
```java
private static final String PASSWORD = "your_mysql_password"; // Change this
```

### Step 3: Build the Project
From the project root:
```bash
mvn clean compile
mvn package
```

### Step 4: Deploy to Tomcat
1. Copy the generated WAR file from `target/hospital-management.war` to `TOMCAT_HOME/webapps/`
2. Or use Tomcat Manager to deploy the WAR.

### Step 5: Start Tomcat
From the Tomcat `bin` directory:
```bash
# On Windows
catalina.bat run

# On Linux/Mac
./catalina.sh run
```

### Step 6: Access the Application
Open a browser and navigate to:
```
http://localhost:8080/hospital-management/
```

## Login Credentials
- Admin: Username: `admin`, Password: `admin123`
- Receptionist: Username: `reception`, Password: `recep123`

## Project Testing
1. Confirm MySQL is running and the `hospital_db` database exists.
2. Execute `DAY 8/database/schema.sql` to create tables and insert sample data.
3. Update `src/main/java/com/example/util/DatabaseConnection.java` with your MySQL password.
4. Build and deploy the WAR, then open:

```text
http://localhost:8080/hospital-management/
```

5. Successful login should redirect to `/dashboard`.
6. Invalid credentials display an error message on the login page.

## Error Logging
- Server-side errors are written to: `WEB-INF/logs/error.log`
- HTTP error pages are routed through `error.jsp` and logged automatically.

## API Endpoints and Payloads
This web application uses servlet form actions rather than separate REST endpoints.

### Authentication
- `GET /hospital-management/register`
  - Show the registration page for new users.

- `POST /hospital-management/register`
  - Payload:
    - `fullName`
    - `username`
    - `password`
    - `role`
  - Example:
    - `fullName=John Doe`
    - `username=johndoe`
    - `password=secret123`
    - `role=receptionist`

- `POST /hospital-management/login`
  - Payload: `username`, `password`
  - Example:
    - `username=admin`
    - `password=admin123`

- `GET /hospital-management/logout`
  - Clears the user session and redirects to login.

### Dashboard
- `GET /hospital-management/dashboard`
  - Loads the dashboard after successful login.

### Patients
- `GET /hospital-management/patients`
  - List all patients.

- `GET /hospital-management/addPatient`
  - Show patient creation form.

- `POST /hospital-management/addPatient`
  - Payload:
    - `firstName`
    - `lastName`
    - `dateOfBirth`
    - `gender`
    - `phone`
    - `email`
    - `address`
    - `bloodGroup`
    - `emergencyContact`

- `GET /hospital-management/editPatient?id={patientId}`
  - Show edit form for the selected patient.

- `POST /hospital-management/updatePatient`
  - Payload:
    - `patientId`
    - `firstName`
    - `lastName`
    - `dateOfBirth`
    - `gender`
    - `phone`
    - `email`
    - `address`
    - `bloodGroup`
    - `emergencyContact`

- `GET /hospital-management/deletePatient?id={patientId}`
  - Deletes the selected patient.

### Doctors
- `GET /hospital-management/doctors`
  - List all doctors.

- `GET /hospital-management/addDoctor`
  - Show doctor creation form.

- `POST /hospital-management/addDoctor`
  - Payload:
    - `firstName`
    - `lastName`
    - `specialization`
    - `qualification`
    - `phone`
    - `email`
    - `experienceYears`
    - `consultationFee`
    - `availableDays`

- `GET /hospital-management/editDoctor?id={doctorId}`
  - Show edit form for the selected doctor.

- `GET /hospital-management/deleteDoctor?id={doctorId}`
  - Deletes the selected doctor.

### Appointments
- `GET /hospital-management/appointments`
  - List all appointments.

- `GET /hospital-management/bookAppointment`
  - Show booking form.

- `POST /hospital-management/bookAppointment`
  - Payload:
    - `patientId`
    - `doctorId`
    - `appointmentDate`
    - `appointmentTime`
    - `symptoms`

- `GET /hospital-management/cancelAppointment?id={appointmentId}`
  - Cancels the selected appointment.

- `GET /hospital-management/viewAppointment?id={appointmentId}`
  - View appointment details.

### Medical Records
- `GET /hospital-management/medicalRecords`
  - List all medical records.

- `GET /hospital-management/addMedicalRecord`
  - Show medical record form.

- `POST /hospital-management/addMedicalRecord`
  - Payload:
    - `patientId`
    - `doctorId`
    - `appointmentId`
    - `diagnosis`
    - `prescription`
    - `testResults`
    - `notes`

- `GET /hospital-management/viewMedicalRecord?id={recordId}`
  - View existing medical record.

- `GET /hospital-management/deleteMedicalRecord?id={recordId}`
  - Delete a medical record.
