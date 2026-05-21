<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    String userName = (String) session.getAttribute("userName");
%>

<h1 style="color: white; margin-bottom: 30px;">Welcome, <%= userName %>!</h1>

<div class="dashboard-grid">
    <div class="dashboard-card">
        <div class="card-icon">👥</div>
        <div class="card-title">Total Patients</div>
        <div class="card-count">${patientCount}</div>
    </div>
    
    <div class="dashboard-card">
        <div class="card-icon">👨‍⚕️</div>
        <div class="card-title">Total Doctors</div>
        <div class="card-count">${doctorCount}</div>
    </div>
    
    <div class="dashboard-card">
        <div class="card-icon">📅</div>
        <div class="card-title">Appointments</div>
        <div class="card-count">${appointmentCount}</div>
    </div>
    
    <div class="dashboard-card">
        <div class="card-icon">📋</div>
        <div class="card-title">Medical Records</div>
        <div class="card-count">${recordCount}</div>
    </div>
</div>

<div style="margin-top: 40px; background: white; border-radius: 10px; padding: 20px;">
    <h3 style="color: #667eea; margin-bottom: 20px;">Quick Actions</h3>
    <div style="display: flex; gap: 15px; flex-wrap: wrap;">
        <a href="${pageContext.request.contextPath}/addPatient" class="btn btn-primary">➕ Add New Patient</a>
        <a href="${pageContext.request.contextPath}/addDoctor" class="btn btn-success">👨‍⚕️ Add New Doctor</a>
        <a href="${pageContext.request.contextPath}/bookAppointment" class="btn btn-warning">📅 Book Appointment</a>
        <a href="${pageContext.request.contextPath}/addMedicalRecord" class="btn btn-info">📝 Add Medical Record</a>
    </div>
</div>

<%@ include file="footer.jsp" %>
