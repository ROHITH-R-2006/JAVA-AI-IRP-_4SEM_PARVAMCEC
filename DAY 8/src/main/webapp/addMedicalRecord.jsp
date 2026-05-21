<%@ include file="header.jsp" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Add Medical Record</h2>

<c:if test="${error != null}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<div class="form-container">
    <form action="${pageContext.request.contextPath}/addMedicalRecord" method="post">
        <div class="form-row">
            <div class="form-group">
                <label for="patientId">Patient *</label>
                <select id="patientId" name="patientId" required>
                    <option value="">-- Select Patient --</option>
                    <c:forEach items="${patients}" var="patient">
                        <option value="${patient.patientId}">${patient.fullName} (ID: ${patient.patientId})</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label for="doctorId">Doctor *</label>
                <select id="doctorId" name="doctorId" required>
                    <option value="">-- Select Doctor --</option>
                    <c:forEach items="${doctors}" var="doctor">
                        <option value="${doctor.doctorId}">${doctor.fullName} - ${doctor.specialization}</option>
                    </c:forEach>
                </select>
            </div>
        </div>
        
        <div class="form-group">
            <label for="appointmentId">Associated Appointment (Optional)</label>
            <input type="number" id="appointmentId" name="appointmentId" placeholder="Appointment ID">
        </div>
        
        <div class="form-group">
            <label for="diagnosis">Diagnosis *</label>
            <textarea id="diagnosis" name="diagnosis" rows="3" required placeholder="Enter diagnosis details..."></textarea>
        </div>
        
        <div class="form-group">
            <label for="prescription">Prescription</label>
            <textarea id="prescription" name="prescription" rows="4" placeholder="Enter prescription details..."></textarea>
        </div>
        
        <div class="form-group">
            <label for="testResults">Test Results</label>
            <textarea id="testResults" name="testResults" rows="3" placeholder="Any test results..."></textarea>
        </div>
        
        <div class="form-group">
            <label for="notes">Additional Notes</label>
            <textarea id="notes" name="notes" rows="2" placeholder="Any additional notes..."></textarea>
        </div>
        
        <div style="display: flex; gap: 10px; margin-top: 20px;">
            <button type="submit" class="btn btn-primary">Save Record</button>
            <a href="${pageContext.request.contextPath}/medicalRecords" class="btn btn-secondary">Cancel</a>
        </div>
    </form>
</div>

<%@ include file="footer.jsp" %>
