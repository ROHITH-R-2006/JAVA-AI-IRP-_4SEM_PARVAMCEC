<%@ include file="header.jsp" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Appointment Management</h2>

<c:if test="${param.success != null}">
    <div class="alert alert-success">${param.success}</div>
</c:if>
<c:if test="${param.error != null}">
    <div class="alert alert-danger">${param.error}</div>
</c:if>

<div style="margin-bottom: 20px; text-align: right;">
    <a href="${pageContext.request.contextPath}/bookAppointment" class="btn btn-success">📅 Book New Appointment</a>
</div>

<div class="table-container">
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Patient</th>
                <th>Doctor</th>
                <th>Date</th>
                <th>Time</th>
                <th>Status</th>
                <th>Symptoms</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${appointments}" var="appointment">
                <tr>
                    <td>${appointment.appointmentId}</td>
                    <td>${appointment.patientName}</td>
                    <td>${appointment.doctorName}</td>
                    <td>${appointment.appointmentDate}</td>
                    <td>${appointment.appointmentTime}</td>
                    <td>
                        <span class="status-${appointment.status}">${appointment.status}</span>
                    </td>
                    <td>${appointment.symptoms}</td>
                    <td class="action-buttons">
                        <a href="${pageContext.request.contextPath}/viewAppointment?id=${appointment.appointmentId}" class="btn btn-info">👁️ View</a>
                        <c:if test="${appointment.status != 'cancelled'}">
                            <a href="${pageContext.request.contextPath}/cancelAppointment?id=${appointment.appointmentId}" 
                               class="btn btn-danger" 
                               onclick="return confirm('Cancel this appointment?')">❌ Cancel</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty appointments}">
                <tr>
                    <td colspan="8" style="text-align: center;">No appointments found</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</div>

<style>
    .status-scheduled { background: #4299e1; color: white; padding: 3px 10px; border-radius: 20px; font-size: 12px; display: inline-block; }
    .status-completed { background: #48bb78; color: white; padding: 3px 10px; border-radius: 20px; font-size: 12px; display: inline-block; }
    .status-cancelled { background: #e53e3e; color: white; padding: 3px 10px; border-radius: 20px; font-size: 12px; display: inline-block; }
    .status-no_show { background: #ed8936; color: white; padding: 3px 10px; border-radius: 20px; font-size: 12px; display: inline-block; }
</style>

<%@ include file="footer.jsp" %>
