<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.util.ErrorLogger" %>
<%
    Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
    String message = (String) request.getAttribute("javax.servlet.error.message");
    Throwable throwable = (Throwable) request.getAttribute("javax.servlet.error.exception");
    String requestUri = (String) request.getAttribute("javax.servlet.error.request_uri");
    if (requestUri == null) {
        requestUri = request.getRequestURI();
    }
    ErrorLogger.log("HTTP error " + statusCode + " on " + requestUri + ": " + message, request, throwable);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Hospital Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="login-container">
        <div class="login-card">
            <h2>An error occurred</h2>
            <p>Sorry, something went wrong while processing your request.</p>
            <p>Error Code: <strong><%= statusCode != null ? statusCode : "Unknown" %></strong></p>
            <p><a href="${pageContext.request.contextPath}/login">Return to Login</a></p>
        </div>
    </div>
</body>
</html>
