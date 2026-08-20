<%-- 
    Document   : sellersignup
    Created on : Aug 15, 2026, 11:22:12 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Seller Registration - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="centered-form-wrapper">
        <div class="centered-form-box">
            <h2>Register as a Seller</h2>

            <form action="FrontController" method="post">
                <input type="hidden" name="action" value="sellerRegister" />

                <label>Business Name:</label>
                <input type="text" name="businessName" required />

                <label>Full Name:</label>
                <input type="text" name="fullName" required />

                <label>Email:</label>
                <input type="email" name="email" required />

                <label>Password:</label>
                <input type="password" name="password" required />

                <button type="submit" class="btn btn-primary">Register as Seller</button>
            </form>

            <p class="text-center mt-3">Already a seller? <a href="sellersignin.jsp">Login here</a></p>
        </div>
    </div>
</body>
</html>
