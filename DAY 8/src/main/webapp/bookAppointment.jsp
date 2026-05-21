<%@ include file="header.jsp" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<h2>Book New Appointment</h2>

<c:if test="${error != null}">
    <div class="alert alert-danger">${error}</div>
</c:if>

<div class="form-container">
    <form action="${pageContext.request.contextPath}/bookAppointment" method="post">
        <div class="form-group">
            <label for="patientId">Select Patient *</label>
            <select id="patientId" name="patientId" required>
                <option value="">-- Select Patient --</option>
                <c:forEach items="${patients}" var="patient">
                    <option value="${patient.patientId}">${patient.fullName} (ID: ${patient.patientId})</option>
                </c:forEach>
            </select>
        </div>
        
        <div class="form-group">
            <label for="doctorId">Select Doctor *</label>
            <select id="doctorId" name="doctorId" required>
                <option value="">-- Select Doctor --</option>
                <c:forEach items="${doctors}" var="doctor">
                    <option value="${doctor.doctorId}">${doctor.fullName} - ${doctor.specialization} (₹${doctor.consultationFee})</option>
                </c:forEach>
            </select>
        </div>
        
        <div class="form-row">
            <div class="form-group">
                <label for="appointmentDate">Appointment Date *</label>
                <input type="date" id="appointmentDate" name="appointmentDate" required>
            </div>
            <div class="form-group">
                <label for="appointmentTime">Appointment Time *</label>
                <input type="time" id="appointmentTime" name="appointmentTime" required>
            </div>
        </div>
        
        <div class="form-group">
            <label for="symptoms">Symptoms / Reason for visit</label>
            <textarea id="symptoms" name="symptoms" rows="3" placeholder="Describe the symptoms..."></textarea>
        </div>
        
        <div class="form-group">
            <label for="remarks">Additional Remarks</label>
            <textarea id="remarks" name="remarks" rows="2" placeholder="Any additional notes..."></textarea>
        </div>
        
        <div style="display: flex; gap: 10px; margin-top: 20px;">
            <button type="submit" class="btn btn-primary">Book Appointment</button>
            <a href="${pageContext.request.contextPath}/appointments" class="btn btn-secondary">Cancel</a>
        </div>
    </form>
</div>

<script>
    // Set minimum date to today
    const today = new Date().toISOString().split('T')[0];
    document.getElementById('appointmentDate').min = today;
</script>

<%@ include file="footer.jsp" %>
