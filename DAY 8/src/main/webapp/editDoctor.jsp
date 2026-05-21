<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Edit Doctor</h1>

<form action="${pageContext.request.contextPath}/updateDoctor" method="post" class="form-container">
    <input type="hidden" name="doctorId" value="${doctor.doctorId}">

    <label for="firstName">First Name</label>
    <input type="text" id="firstName" name="firstName" value="${doctor.firstName}" required class="form-input">

    <label for="lastName">Last Name</label>
    <input type="text" id="lastName" name="lastName" value="${doctor.lastName}" required class="form-input">

    <label for="specialization">Specialization</label>
    <input type="text" id="specialization" name="specialization" value="${doctor.specialization}" required class="form-input">

    <label for="qualification">Qualification</label>
    <input type="text" id="qualification" name="qualification" value="${doctor.qualification}" class="form-input">

    <label for="phone">Phone</label>
    <input type="text" id="phone" name="phone" value="${doctor.phone}" required class="form-input">

    <label for="email">Email</label>
    <input type="email" id="email" name="email" value="${doctor.email}" class="form-input">

    <label for="experienceYears">Experience Years</label>
    <input type="number" id="experienceYears" name="experienceYears" value="${doctor.experienceYears}" class="form-input">

    <label for="consultationFee">Consultation Fee</label>
    <input type="number" step="0.01" id="consultationFee" name="consultationFee" value="${doctor.consultationFee}" class="form-input">

    <label for="availableDays">Available Days</label>
    <input type="text" id="availableDays" name="availableDays" value="${doctor.availableDays}" class="form-input">

    <button type="submit" class="btn btn-primary">Update Doctor</button>
    <a href="${pageContext.request.contextPath}/doctors" class="btn btn-secondary">Cancel</a>
</form>

<%@ include file="footer.jsp" %>
