<%-- 
    Document   : sellersignin
    Created on : Aug 15, 2026, 11:22:53 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Seller Login - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="centered-form-wrapper">
        <div class="centered-form-box">
            <h2>Seller Login</h2>

            <c:choose>
                <c:when test="${loginStatus == 'NO_ACCOUNT'}">
                    <p style="color:red;">No seller account found with that email.</p>
                </c:when>
                <c:when test="${loginStatus == 'NOT_VERIFIED'}">
                    <p style="color:red;">Please verify your email before logging in.</p>
                </c:when>
                <c:when test="${loginStatus == 'WRONG_PASSWORD'}">
                    <p style="color:red;">Incorrect password.</p>
                </c:when>
                <c:when test="${loginStatus == 'DB_ERROR'}">
                    <p style="color:red;">Something went wrong. Try again.</p>
                </c:when>
            </c:choose>

            <form action="FrontController" method="post">
                <input type="hidden" name="action" value="sellerLogin" />

                <label>Email:</label>
                <input type="email" name="email" required />

                <label>Password:</label>
                <input type="password" name="password" required />

                <button type="submit" class="btn btn-primary">Login</button>
            </form>

            <p class="text-center mt-3">New seller? <a href="sellersignup.jsp">Register here</a></p>
        </div>
    </div>
</body>
</html>
