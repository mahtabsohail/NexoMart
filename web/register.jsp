<%-- 
    Document   : register
    Created on : Aug 13, 2026, 11:15:02 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="centered-form-wrapper">
        <div class="centered-form-box">
            <h2>Create your NexoMart account</h2>

            <c:if test="${not empty error}">
                <p style="color:red;">${error}</p>
            </c:if>

            <form action="FrontController" method="post">
                <input type="hidden" name="action" value="register" />

                <label>Full Name:</label>
                <input type="text" name="fullName" required />

                <label>Email:</label>
                <input type="email" name="email" required />

                <label>Password:</label>
                <input type="password" name="password" required />

                <button type="submit" class="btn btn-primary">Register</button>
            </form>

            <p class="text-center mt-3">Already have an account? <a href="login.jsp">Login here</a></p>
        </div>
    </div>
</body>
</html>
