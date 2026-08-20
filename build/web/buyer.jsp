<%-- 
    Document   : buyer
    Created on : Aug 14, 2026, 11:27:01 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<%
    if (session.getAttribute("buyerId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Buyer Dashboard - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="centered-form-wrapper" style="min-height:70vh;">
        <div class="centered-form-box text-center">
            <h2>Welcome, ${email}!</h2>
            <p>You're logged in. This is your buyer dashboard.</p>
            <a href="FrontController?action=viewProducts" class="btn btn-primary d-block mb-2">Browse Products</a>
            <a href="FrontController?action=viewCart" class="btn btn-outline-primary d-block mb-2">My Cart</a>
            <a href="FrontController?action=viewWishlist" class="btn btn-outline-primary d-block mb-2">My Wishlist</a>
            <a href="FrontController?action=viewOrders" class="btn btn-outline-primary d-block mb-2">My Orders</a>
            <a href="FrontController?action=logout" class="btn btn-outline-danger d-block">Logout</a>
        </div>
    </div>
</body>
</html>
