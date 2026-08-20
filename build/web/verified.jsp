<%-- 
    Document   : verified
    Created on : Aug 14, 2026, 11:15:49 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Email Verification - NexoMart</title>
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
                <c:when test="${status == 'VERIFIED'}">
                    <h2>Your account is now verified!</h2>
                    <p><a href="login.jsp">Go to login</a></p>
                </c:when>
                <c:when test="${status == 'ALREADY_VERIFIED'}">
                    <h2>This account was already verified.</h2>
                    <p><a href="login.jsp">Go to login</a></p>
                </c:when>
                <c:otherwise>
                    <h2>Invalid or expired verification link.</h2>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
