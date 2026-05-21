<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Appointment Details</h1>

<div class="card" style="background: #ffffff; padding: 25px; border-radius: 12px; box-shadow: 0 10px 30px rgba(0,0,0,0.08);">
    <p><strong>Appointment ID:</strong> ${appointment.appointmentId}</p>
    <p><strong>Patient:</strong> ${appointment.patientName}</p>
    <p><strong>Doctor:</strong> ${appointment.doctorName}</p>
    <p><strong>Date:</strong> ${appointment.appointmentDate}</p>
    <p><strong>Time:</strong> ${appointment.appointmentTime}</p>
    <p><strong>Status:</strong> ${appointment.status}</p>
    <p><strong>Symptoms:</strong> ${appointment.symptoms}</p>
    <p><strong>Remarks:</strong> ${appointment.remarks}</p>
    <a href="${pageContext.request.contextPath}/appointments" class="btn btn-secondary">Back to Appointments</a>
</div>

<%@ include file="footer.jsp" %>
