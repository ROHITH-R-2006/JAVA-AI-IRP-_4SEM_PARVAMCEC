<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Edit Patient</h1>

<form action="${pageContext.request.contextPath}/updatePatient" method="post" class="form-container">
    <input type="hidden" name="patientId" value="${patient.patientId}">

    <label for="firstName">First Name</label>
    <input type="text" id="firstName" name="firstName" value="${patient.firstName}" required class="form-input">

    <label for="lastName">Last Name</label>
    <input type="text" id="lastName" name="lastName" value="${patient.lastName}" required class="form-input">

    <label for="dateOfBirth">Date of Birth</label>
    <input type="date" id="dateOfBirth" name="dateOfBirth" value="${patient.dateOfBirth}" required class="form-input">

    <label for="gender">Gender</label>
    <select id="gender" name="gender" required class="form-input">
        <option value="Male" ${patient.gender == 'Male' ? 'selected' : ''}>Male</option>
        <option value="Female" ${patient.gender == 'Female' ? 'selected' : ''}>Female</option>
        <option value="Other" ${patient.gender == 'Other' ? 'selected' : ''}>Other</option>
    </select>

    <label for="phone">Phone</label>
    <input type="text" id="phone" name="phone" value="${patient.phone}" required class="form-input">

    <label for="email">Email</label>
    <input type="email" id="email" name="email" value="${patient.email}" required class="form-input">

    <label for="bloodGroup">Blood Group</label>
    <input type="text" id="bloodGroup" name="bloodGroup" value="${patient.bloodGroup}" class="form-input">

    <label for="emergencyContact">Emergency Contact</label>
    <input type="text" id="emergencyContact" name="emergencyContact" value="${patient.emergencyContact}" class="form-input">

    <label for="address">Address</label>
    <textarea id="address" name="address" rows="4" class="form-input">${patient.address}</textarea>

    <button type="submit" class="btn btn-primary">Update Patient</button>
    <a href="${pageContext.request.contextPath}/patients" class="btn btn-secondary">Cancel</a>
</form>

<%@ include file="footer.jsp" %>
