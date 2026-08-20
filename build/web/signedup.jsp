<%-- 
    Document   : signedup
    Created on : Aug 13, 2026, 11:20:22 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Status - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="centered-form-wrapper">
        <div class="centered-form-box text-center">
            <c:choose>
                <c:when test="${result == 'SUCCESS'}">
                    <h2>Registration successful!</h2>
                    <p>We've sent a verification link to your email. Please check your inbox (and spam folder) and click it to activate your account.</p>
                </c:when>
                <c:when test="${result == 'SIGNUP_OK_EMAIL_FAILED'}">
                    <h2>Account created, but we couldn't send the verification email.</h2>
                    <p>Please contact support or try registering again.</p>
                </c:when>
                <c:when test="${result == 'EMAIL_ALREADY_EXISTS'}">
                    <h2>This email is already registered.</h2>
                    <p><a href="login.jsp">Try logging in instead</a></p>
                </c:when>
                <c:otherwise>
                    <h2>Something went wrong.</h2>
                    <p>Please try again later.</p>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
