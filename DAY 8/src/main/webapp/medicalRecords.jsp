<%@ include file="header.jsp" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Medical Records</h2>

<c:if test="${param.success != null}">
    <div class="alert alert-success">${param.success}</div>
</c:if>
<c:if test="${param.error != null}">
    <div class="alert alert-danger">${param.error}</div>
</c:if>

<div style="margin-bottom: 20px; text-align: right;">
    <a href="${pageContext.request.contextPath}/addMedicalRecord" class="btn btn-success">📝 Add Medical Record</a>
</div>

<div class="table-container">
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Patient</th>
                <th>Doctor</th>
                <th>Diagnosis</th>
                <th>Prescription</th>
                <th>Date</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${medicalRecords}" var="record">
                <tr>
                    <td>${record.recordId}</td>
                    <td>${record.patientName}</td>
                    <td>${record.doctorName}</td>
                    <td>${record.diagnosis}</td>
                    <td>${record.prescription}</td>
                    <td>${record.recordDate}</td>
                    <td class="action-buttons">
                        <a href="${pageContext.request.contextPath}/viewMedicalRecord?id=${record.recordId}" class="btn btn-info">👁️ View</a>
                        <a href="${pageContext.request.contextPath}/deleteMedicalRecord?id=${record.recordId}" 
                           class="btn btn-danger" 
                           onclick="return confirm('Delete this medical record?')">🗑️ Delete</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty medicalRecords}">
                <tr>
                    <td colspan="7" style="text-align: center;">No medical records found</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</div>

<%@ include file="footer.jsp" %>
