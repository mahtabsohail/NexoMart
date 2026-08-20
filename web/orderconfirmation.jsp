<%-- 
    Document   : orderconfirmation
    Created on : Aug 20, 2026, 2:23:31 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Order Confirmation - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="centered-form-wrapper" style="min-height:70vh;">
        <div class="centered-form-box text-center">
            <c:choose>
                <c:when test="${checkoutStatus == 'SUCCESS'}">
                    <h2 style="color:var(--primary-green);">✓ Order Placed!</h2>
                    <p>Your order <b>#${orderId}</b> has been placed successfully.</p>
                    <p class="text-muted">Thank you for shopping with NexoMart.</p>
                </c:when>
                <c:when test="${checkoutStatus == 'EMPTY_CART'}">
                    <h2>Your cart is empty</h2>
                    <p>Add some products before checking out.</p>
                </c:when>
                <c:otherwise>
                    <h2>Something went wrong</h2>
                    <p>Please try again.</p>
                </c:otherwise>
            </c:choose>

            <a href="FrontController?action=viewProducts" class="btn btn-primary d-block mt-3">Continue Shopping</a>
            <a href="FrontController?action=viewOrders" class="btn btn-outline-primary d-block mt-2">View My Orders</a>
        </div>
    </div>
</body>
</html>
