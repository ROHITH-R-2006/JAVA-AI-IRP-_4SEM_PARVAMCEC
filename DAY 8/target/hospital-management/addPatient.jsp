<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Add New Patient</h1>

<form action="${pageContext.request.contextPath}/addPatient" method="post" class="form-container">
    <label for="firstName">First Name</label>
    <input type="text" id="firstName" name="firstName" required class="form-input">

    <label for="lastName">Last Name</label>
    <input type="text" id="lastName" name="lastName" required class="form-input">

    <label for="dateOfBirth">Date of Birth</label>
    <input type="date" id="dateOfBirth" name="dateOfBirth" required class="form-input">

    <label for="gender">Gender</label>
    <select id="gender" name="gender" required class="form-input">
        <option value="">Select Gender</option>
        <option value="Male">Male</option>
        <option value="Female">Female</option>
        <option value="Other">Other</option>
    </select>

    <label for="phone">Phone</label>
    <input type="text" id="phone" name="phone" required class="form-input">

    <label for="email">Email</label>
    <input type="email" id="email" name="email" required class="form-input">

    <label for="bloodGroup">Blood Group</label>
    <input type="text" id="bloodGroup" name="bloodGroup" class="form-input">

    <label for="emergencyContact">Emergency Contact</label>
    <input type="text" id="emergencyContact" name="emergencyContact" class="form-input">

    <label for="address">Address</label>
    <textarea id="address" name="address" rows="4" class="form-input"></textarea>

    <button type="submit" class="btn btn-success">Save Patient</button>
    <a href="${pageContext.request.contextPath}/patients" class="btn btn-secondary">Cancel</a>
</form>

<%@ include file="footer.jsp" %>
