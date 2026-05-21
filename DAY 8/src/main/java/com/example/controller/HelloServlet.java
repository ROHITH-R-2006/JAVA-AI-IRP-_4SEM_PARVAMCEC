package com.example.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.example.dao.AppointmentDAO;
import com.example.dao.DoctorDAO;
import com.example.dao.MedicalRecordDAO;
import com.example.dao.PatientDAO;
import com.example.dao.UserDAO;
import com.example.model.Appointment;
import com.example.model.Doctor;
import com.example.model.MedicalRecord;
import com.example.model.Patient;
import com.example.model.User;
import com.example.util.DatabaseConnection;
import com.example.util.ErrorLogger;

/**
 * Main Controller Servlet - Handles all requests
 * Implements all Servlet lifecycle methods
 */
@WebServlet(urlPatterns = {
        "/login", "/register", "/logout", "/dashboard",
        "/patients", "/addPatient", "/updatePatient", "/editPatient", "/deletePatient", "/searchPatient",
        "/doctors", "/searchDoctor", "/addDoctor", "/updateDoctor", "/editDoctor", "/deleteDoctor",
        "/appointments", "/bookAppointment", "/cancelAppointment", "/viewAppointment",
        "/medicalRecords", "/addMedicalRecord", "/viewMedicalRecord", "/deleteMedicalRecord"
})
public class HelloServlet extends HttpServlet {
    
    private PatientDAO patientDAO;
    private DoctorDAO doctorDAO;
    private AppointmentDAO appointmentDAO;
    private MedicalRecordDAO medicalRecordDAO;
    private UserDAO userDAO;
    
    @Override
    public void init() throws ServletException {
        System.out.println("HelloServlet initialized - Starting Hospital Management System");
        try {
            ErrorLogger.init(getServletContext());
            patientDAO = new PatientDAO();
            doctorDAO = new DoctorDAO();
            appointmentDAO = new AppointmentDAO();
            medicalRecordDAO = new MedicalRecordDAO();
            userDAO = new UserDAO();
            DatabaseConnection.getConnection();
            System.out.println("Database connection established successfully");
        } catch (Exception e) {
            System.err.println("Failed to initialize database connection: " + e.getMessage());
            throw new ServletException("Database initialization failed", e);
        }
    }
    
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        System.out.println("Service method called - Request URI: " + request.getRequestURI());
        String path = request.getServletPath();
        boolean isLoginPage = path.equals("/login") || path.equals("/login.jsp");
        boolean isLoginAction = path.equals("/login");
        boolean isRegisterPage = path.equals("/register");
        boolean isRegisterAction = path.equals("/register");

        if (!isLoginPage && !isLoginAction && !isRegisterPage && !isRegisterAction) {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                response.sendRedirect(request.getContextPath() + "/login");
                return;
            }
        }
        super.service(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getServletPath();
        System.out.println("doGet called with action: " + action);
        try {
            switch (action) {
                case "/login":
                    showLoginPage(request, response);
                    break;
                case "/register":
                    showRegisterPage(request, response);
                    break;
                case "/logout":
                    logout(request, response);
                    break;
                case "/dashboard":
                    showDashboard(request, response);
                    break;
                case "/patients":
                    listPatients(request, response);
                    break;
                case "/addPatient":
                    showAddPatientForm(request, response);
                    break;
                case "/editPatient":
                    showEditPatientForm(request, response);
                    break;
                case "/deletePatient":
                    deletePatient(request, response);
                    break;
                case "/searchPatient":
                    searchPatients(request, response);
                    break;
                case "/doctors":
                    listDoctors(request, response);
                    break;
                case "/searchDoctor":
                    searchDoctors(request, response);
                    break;
                case "/addDoctor":
                    showAddDoctorForm(request, response);
                    break;
                case "/editDoctor":
                    showEditDoctorForm(request, response);
                    break;
                case "/deleteDoctor":
                    deleteDoctor(request, response);
                    break;
                case "/appointments":
                    listAppointments(request, response);
                    break;
                case "/bookAppointment":
                    showBookAppointmentForm(request, response);
                    break;
                case "/cancelAppointment":
                    cancelAppointment(request, response);
                    break;
                case "/viewAppointment":
                    viewAppointmentDetails(request, response);
                    break;
                case "/medicalRecords":
                    listMedicalRecords(request, response);
                    break;
                case "/addMedicalRecord":
                    showAddMedicalRecordForm(request, response);
                    break;
                case "/viewMedicalRecord":
                    viewMedicalRecordDetails(request, response);
                    break;
                case "/deleteMedicalRecord":
                    deleteMedicalRecord(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/dashboard");
                    break;
            }
        } catch (Exception e) {
            ErrorLogger.log("Error in doGet", request, e);
            request.setAttribute("error", "An error occurred: " + e.getMessage());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getServletPath();
        System.out.println("doPost called with action: " + action);
        try {
            switch (action) {
                case "/login":
                    processLogin(request, response);
                    break;
                case "/register":
                    processRegister(request, response);
                    break;
                case "/addPatient":
                    addPatient(request, response);
                    break;
                case "/updatePatient":
                    updatePatient(request, response);
                    break;
                case "/addDoctor":
                    addDoctor(request, response);
                    break;
                case "/updateDoctor":
                    updateDoctor(request, response);
                    break;
                case "/bookAppointment":
                    bookAppointment(request, response);
                    break;
                case "/addMedicalRecord":
                    addMedicalRecord(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/dashboard");
                    break;
            }
        } catch (Exception e) {
            ErrorLogger.log("Error in doPost", request, e);
            request.setAttribute("error", "An error occurred: " + e.getMessage());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        }
    }
    
    @Override
    public void destroy() {
        System.out.println("HelloServlet destroyed - Cleaning up resources");
        DatabaseConnection.closeConnection();
        System.out.println("Database connection closed");
    }
    
    private void showLoginPage(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    private void showRegisterPage(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }
    
    private void processRegister(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if (fullName != null) fullName = fullName.trim();
        if (username != null) username = username.trim();
        if (password != null) password = password.trim();
        if (role != null) role = role.trim();

        if (fullName == null || fullName.isEmpty() || username == null || username.isEmpty() ||
                password == null || password.isEmpty() || role == null || role.isEmpty()) {
            ErrorLogger.log("Registration failed due to missing fields", request);
            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        try {
            if (userDAO.userExists(username)) {
                ErrorLogger.log("Registration failed: username already exists", request);
                request.setAttribute("error", "Username already exists. Choose another username.");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
                return;
            }

            User user = new User();
            user.setFullName(fullName);
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(role);

            boolean registered = userDAO.addUser(user);
            if (registered) {
                request.setAttribute("success", "Registration successful. Please log in.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            } else {
                ErrorLogger.log("Registration failed during addUser", request);
                request.setAttribute("error", "Registration failed. Please try again.");
                request.getRequestDispatcher("/register.jsp").forward(request, response);
            }
        } catch (Exception e) {
            ErrorLogger.log("Register error", request, e);
            request.setAttribute("error", "Unable to register: " + e.getMessage());
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
    
    private void processLogin(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        if (username != null) {
            username = username.trim();
        }
        if (password != null) {
            password = password.trim();
        }
        try {
            User user = userDAO.authenticate(username, password);
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setAttribute("userRole", user.getRole());
                session.setAttribute("userName", user.getFullName());
                response.sendRedirect(request.getContextPath() + "/dashboard");
            } else {
                ErrorLogger.log("Invalid login attempt", request);
                request.setAttribute("error", "Invalid username or password");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            ErrorLogger.log("Login error", request, e);
            request.setAttribute("error", "Unable to log in: " + e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
    
    private void logout(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/login");
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int patientCount = patientDAO.getAllPatients().size();
        int doctorCount = doctorDAO.getAllDoctors().size();
        int appointmentCount = appointmentDAO.getAllAppointments().size();
        int recordCount = medicalRecordDAO.getAllMedicalRecords().size();

        request.setAttribute("patientCount", patientCount);
        request.setAttribute("doctorCount", doctorCount);
        request.setAttribute("appointmentCount", appointmentCount);
        request.setAttribute("recordCount", recordCount);
        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
    
    private void listPatients(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Patient> patients = patientDAO.getAllPatients();
        request.setAttribute("patients", patients);
        request.getRequestDispatcher("/patients.jsp").forward(request, response);
    }
    
    private void showAddPatientForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/addPatient.jsp").forward(request, response);
    }
    
    private void addPatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Patient patient = new Patient();
        patient.setFirstName(request.getParameter("firstName"));
        patient.setLastName(request.getParameter("lastName"));
        patient.setDateOfBirth(Date.valueOf(request.getParameter("dateOfBirth")));
        patient.setGender(request.getParameter("gender"));
        patient.setPhone(request.getParameter("phone"));
        patient.setEmail(request.getParameter("email"));
        patient.setAddress(request.getParameter("address"));
        patient.setBloodGroup(request.getParameter("bloodGroup"));
        patient.setEmergencyContact(request.getParameter("emergencyContact"));
        boolean success = patientDAO.addPatient(patient);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/patients?success=Patient added successfully");
        } else {
            request.setAttribute("error", "Failed to add patient");
            request.getRequestDispatcher("/addPatient.jsp").forward(request, response);
        }
    }
    
    private void showEditPatientForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int patientId = Integer.parseInt(request.getParameter("id"));
        Patient patient = patientDAO.getPatientById(patientId);
        request.setAttribute("patient", patient);
        request.getRequestDispatcher("/editPatient.jsp").forward(request, response);
    }
    
    private void updatePatient(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Patient patient = new Patient();
        patient.setPatientId(Integer.parseInt(request.getParameter("patientId")));
        patient.setFirstName(request.getParameter("firstName"));
        patient.setLastName(request.getParameter("lastName"));
        patient.setDateOfBirth(Date.valueOf(request.getParameter("dateOfBirth")));
        patient.setGender(request.getParameter("gender"));
        patient.setPhone(request.getParameter("phone"));
        patient.setEmail(request.getParameter("email"));
        patient.setAddress(request.getParameter("address"));
        patient.setBloodGroup(request.getParameter("bloodGroup"));
        patient.setEmergencyContact(request.getParameter("emergencyContact"));
        boolean success = patientDAO.updatePatient(patient);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/patients?success=Patient updated successfully");
        } else {
            request.setAttribute("error", "Failed to update patient");
            request.setAttribute("patient", patient);
            request.getRequestDispatcher("/editPatient.jsp").forward(request, response);
        }
    }
    
    private void deletePatient(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        int patientId = Integer.parseInt(request.getParameter("id"));
        boolean success = patientDAO.deletePatient(patientId);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/patients?success=Patient deleted successfully");
        } else {
            response.sendRedirect(request.getContextPath() + "/patients?error=Failed to delete patient");
        }
    }
    
    private void searchPatients(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<Patient> patients = patientDAO.searchPatients(keyword);
        request.setAttribute("patients", patients);
        request.setAttribute("searchKeyword", keyword);
        request.getRequestDispatcher("/patients.jsp").forward(request, response);
    }
    
    private void searchDoctors(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<Doctor> doctors = doctorDAO.getDoctorsBySpecialization(keyword);
        request.setAttribute("doctors", doctors);
        request.setAttribute("searchKeyword", keyword);
        request.getRequestDispatcher("/doctors.jsp").forward(request, response);
    }
    
    private void listDoctors(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        request.setAttribute("doctors", doctors);
        request.getRequestDispatcher("/doctors.jsp").forward(request, response);
    }
    
    private void showAddDoctorForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/addDoctor.jsp").forward(request, response);
    }
    
    private void addDoctor(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Doctor doctor = new Doctor();
        doctor.setFirstName(request.getParameter("firstName"));
        doctor.setLastName(request.getParameter("lastName"));
        doctor.setSpecialization(request.getParameter("specialization"));
        doctor.setQualification(request.getParameter("qualification"));
        doctor.setPhone(request.getParameter("phone"));
        doctor.setEmail(request.getParameter("email"));
        doctor.setExperienceYears(Integer.parseInt(request.getParameter("experienceYears")));
        doctor.setConsultationFee(new java.math.BigDecimal(request.getParameter("consultationFee")));
        doctor.setAvailableDays(request.getParameter("availableDays"));
        boolean success = doctorDAO.addDoctor(doctor);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/doctors?success=Doctor added successfully");
        } else {
            request.setAttribute("error", "Failed to add doctor");
            request.getRequestDispatcher("/addDoctor.jsp").forward(request, response);
        }
    }
    
    private void showEditDoctorForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int doctorId = Integer.parseInt(request.getParameter("id"));
        Doctor doctor = doctorDAO.getDoctorById(doctorId);
        request.setAttribute("doctor", doctor);
        request.getRequestDispatcher("/editDoctor.jsp").forward(request, response);
    }
    
    private void updateDoctor(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Doctor doctor = new Doctor();
        doctor.setDoctorId(Integer.parseInt(request.getParameter("doctorId")));
        doctor.setFirstName(request.getParameter("firstName"));
        doctor.setLastName(request.getParameter("lastName"));
        doctor.setSpecialization(request.getParameter("specialization"));
        doctor.setQualification(request.getParameter("qualification"));
        doctor.setPhone(request.getParameter("phone"));
        doctor.setEmail(request.getParameter("email"));
        doctor.setExperienceYears(Integer.parseInt(request.getParameter("experienceYears")));
        doctor.setConsultationFee(new java.math.BigDecimal(request.getParameter("consultationFee")));
        doctor.setAvailableDays(request.getParameter("availableDays"));
        boolean success = doctorDAO.updateDoctor(doctor);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/doctors?success=Doctor updated successfully");
        } else {
            request.setAttribute("error", "Failed to update doctor");
            request.setAttribute("doctor", doctor);
            request.getRequestDispatcher("/editDoctor.jsp").forward(request, response);
        }
    }
    
    private void deleteDoctor(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        int doctorId = Integer.parseInt(request.getParameter("id"));
        boolean success = doctorDAO.deleteDoctor(doctorId);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/doctors?success=Doctor deleted successfully");
        } else {
            response.sendRedirect(request.getContextPath() + "/doctors?error=Failed to delete doctor");
        }
    }
    
    private void listAppointments(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        request.setAttribute("appointments", appointments);
        request.getRequestDispatcher("/appointments.jsp").forward(request, response);
    }
    
    private void showBookAppointmentForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Patient> patients = patientDAO.getAllPatients();
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);
        request.getRequestDispatcher("/bookAppointment.jsp").forward(request, response);
    }
    
    private void bookAppointment(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        Appointment appointment = new Appointment();
        appointment.setPatientId(Integer.parseInt(request.getParameter("patientId")));
        appointment.setDoctorId(Integer.parseInt(request.getParameter("doctorId")));
        appointment.setAppointmentDate(Date.valueOf(request.getParameter("appointmentDate")));
        appointment.setAppointmentTime(Time.valueOf(request.getParameter("appointmentTime") + ":00"));
        appointment.setSymptoms(request.getParameter("symptoms"));
        appointment.setRemarks(request.getParameter("remarks"));
        boolean success = appointmentDAO.bookAppointment(appointment);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/appointments?success=Appointment booked successfully");
        } else {
            request.setAttribute("error", "Failed to book appointment");
            List<Patient> patients = patientDAO.getAllPatients();
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            request.setAttribute("patients", patients);
            request.setAttribute("doctors", doctors);
            request.getRequestDispatcher("/bookAppointment.jsp").forward(request, response);
        }
    }
    
    private void cancelAppointment(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        int appointmentId = Integer.parseInt(request.getParameter("id"));
        boolean success = appointmentDAO.cancelAppointment(appointmentId);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/appointments?success=Appointment cancelled successfully");
        } else {
            response.sendRedirect(request.getContextPath() + "/appointments?error=Failed to cancel appointment");
        }
    }
    
    private void viewAppointmentDetails(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int appointmentId = Integer.parseInt(request.getParameter("id"));
        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        request.setAttribute("appointment", appointment);
        request.getRequestDispatcher("/viewAppointment.jsp").forward(request, response);
    }
    
    private void listMedicalRecords(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<MedicalRecord> records = medicalRecordDAO.getAllMedicalRecords();
        request.setAttribute("medicalRecords", records);
        request.getRequestDispatcher("/medicalRecords.jsp").forward(request, response);
    }
    
    private void showAddMedicalRecordForm(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        List<Patient> patients = patientDAO.getAllPatients();
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        request.setAttribute("patients", patients);
        request.setAttribute("doctors", doctors);
        request.getRequestDispatcher("/addMedicalRecord.jsp").forward(request, response);
    }
    
    private void addMedicalRecord(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        MedicalRecord record = new MedicalRecord();
        record.setPatientId(Integer.parseInt(request.getParameter("patientId")));
        record.setDoctorId(Integer.parseInt(request.getParameter("doctorId")));
        String appointmentIdParam = request.getParameter("appointmentId");
        if (appointmentIdParam != null && !appointmentIdParam.isEmpty()) {
            record.setAppointmentId(Integer.parseInt(appointmentIdParam));
        }
        record.setDiagnosis(request.getParameter("diagnosis"));
        record.setPrescription(request.getParameter("prescription"));
        record.setTestResults(request.getParameter("testResults"));
        record.setNotes(request.getParameter("notes"));
        boolean success = medicalRecordDAO.addMedicalRecord(record);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/medicalRecords?success=Medical record added successfully");
        } else {
            request.setAttribute("error", "Failed to add medical record");
            List<Patient> patients = patientDAO.getAllPatients();
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            request.setAttribute("patients", patients);
            request.setAttribute("doctors", doctors);
            request.getRequestDispatcher("/addMedicalRecord.jsp").forward(request, response);
        }
    }
    
    private void viewMedicalRecordDetails(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        int recordId = Integer.parseInt(request.getParameter("id"));
        MedicalRecord record = medicalRecordDAO.getMedicalRecordById(recordId);
        request.setAttribute("medicalRecord", record);
        request.getRequestDispatcher("/viewMedicalRecord.jsp").forward(request, response);
    }
    
    private void deleteMedicalRecord(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        int recordId = Integer.parseInt(request.getParameter("id"));
        boolean success = medicalRecordDAO.deleteMedicalRecord(recordId);
        if (success) {
            response.sendRedirect(request.getContextPath() + "/medicalRecords?success=Medical record deleted successfully");
        } else {
            response.sendRedirect(request.getContextPath() + "/medicalRecords?error=Failed to delete medical record");
        }
    }
}
