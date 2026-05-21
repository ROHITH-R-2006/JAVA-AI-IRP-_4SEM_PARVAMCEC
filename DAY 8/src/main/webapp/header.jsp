<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    String userRole = (String) session.getAttribute("userRole");
    String userName = (String) session.getAttribute("userName");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hospital Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/dashboard" class="navbar-brand">🏥 HMS</a>
            <div class="navbar-menu">
                <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                <a href="${pageContext.request.contextPath}/patients">Patients</a>
                <a href="${pageContext.request.contextPath}/doctors">Doctors</a>
                <a href="${pageContext.request.contextPath}/appointments">Appointments</a>
                <a href="${pageContext.request.contextPath}/medicalRecords">Medical Records</a>
                <div class="user-info">
                    <span class="user-name">👤 <%= userName %></span>
                    <span class="user-name">🎭 <%= userRole %></span>
                    <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger" style="padding: 5px 10px;">Logout</a>
                </div>
            </div>
        </div>
    </nav>
    <div class="container">
