<%-- 
    Document   : seller
    Created on : Aug 15, 2026, 11:23:35 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<%
    if (session.getAttribute("sellerId") == null) {
        response.sendRedirect("sellersignin.jsp");
        return;
    }
%>
<html>
<head>
    <title>Seller Dashboard - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="centered-form-wrapper" style="min-height:70vh;">
        <div class="centered-form-box text-center">
            <h2>Welcome, Seller ${email}!</h2>
            <p>This is your seller dashboard.</p>
            <a href="FrontController?action=showUploadForm" class="btn btn-primary d-block mb-2">Upload a New Product</a>
            <a href="FrontController?action=viewProducts" class="btn btn-outline-primary d-block mb-2">View All Products</a>
            <a href="FrontController?action=logout" class="btn btn-outline-danger d-block">Logout</a>
        </div>
    </div>
</body>
</html>
