<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Medical Record Details</h1>

<div class="card" style="background: #ffffff; padding: 25px; border-radius: 12px; box-shadow: 0 10px 30px rgba(0,0,0,0.08);">
    <p><strong>Record ID:</strong> ${medicalRecord.id}</p>
    <p><strong>Patient:</strong> ${medicalRecord.patientName}</p>
    <p><strong>Doctor:</strong> ${medicalRecord.doctorName}</p>
    <p><strong>Diagnosis:</strong> ${medicalRecord.diagnosis}</p>
    <p><strong>Treatment:</strong> ${medicalRecord.treatment}</p>
    <p><strong>Date:</strong> ${medicalRecord.recordDate}</p>
    <a href="${pageContext.request.contextPath}/medicalRecords" class="btn btn-secondary">Back to Records</a>
</div>

<%@ include file="footer.jsp" %>
