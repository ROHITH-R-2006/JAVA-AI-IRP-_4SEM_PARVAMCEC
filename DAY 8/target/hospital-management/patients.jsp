<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Patient Management</h1>

<div class="page-actions">
    <form action="${pageContext.request.contextPath}/searchPatient" method="get" style="display: inline-flex; gap: 10px; align-items: center;">
        <input type="text" name="keyword" placeholder="Search patients by name or phone" value="${param.keyword}" class="form-input">
        <button type="submit" class="btn btn-primary">Search</button>
    </form>
    <a href="${pageContext.request.contextPath}/addPatient" class="btn btn-success">Add Patient</a>
</div>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Gender</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Blood Group</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="patient" items="${patients}">
            <tr>
                <td>${patient.patientId}</td>
                <td>${patient.fullName}</td>
                <td>${patient.gender}</td>
                <td>${patient.phone}</td>
                <td>${patient.email}</td>
                <td>${patient.bloodGroup}</td>
                <td class="action-links">
                    <a href="${pageContext.request.contextPath}/editPatient?id=${patient.patientId}" class="btn btn-primary">Edit</a>
                    <a href="${pageContext.request.contextPath}/deletePatient?id=${patient.patientId}" class="btn btn-danger">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="footer.jsp" %>
