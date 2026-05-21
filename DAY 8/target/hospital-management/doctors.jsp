<%@ include file="header.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Doctor Management</h1>

<div class="page-actions">
    <form action="${pageContext.request.contextPath}/searchDoctor" method="get" style="display: inline-flex; gap: 10px; align-items: center;">
        <input type="text" name="keyword" placeholder="Search doctors by name or specialization" value="${param.keyword}" class="form-input">
        <button type="submit" class="btn btn-primary">Search</button>
    </form>
    <a href="${pageContext.request.contextPath}/addDoctor" class="btn btn-success">Add Doctor</a>
</div>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Specialization</th>
            <th>Phone</th>
            <th>Email</th>
            <th>Actions</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="doctor" items="${doctors}">
            <tr>
                <td>${doctor.doctorId}</td>
                <td>${doctor.fullName}</td>
                <td>${doctor.specialization}</td>
                <td>${doctor.phone}</td>
                <td>${doctor.email}</td>
                <td class="action-links">
                    <a href="${pageContext.request.contextPath}/editDoctor?id=${doctor.doctorId}" class="btn btn-primary">Edit</a>
                    <a href="${pageContext.request.contextPath}/deleteDoctor?id=${doctor.doctorId}" class="btn btn-danger">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="footer.jsp" %>
