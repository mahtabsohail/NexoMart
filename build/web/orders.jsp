<%-- 
    Document   : orders
    Created on : Aug 20, 2026, 2:25:18 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Orders - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="container mt-4">
        <h2 class="mb-4">My Orders</h2>

        <c:if test="${empty orders}">
            <p class="text-muted">You haven't placed any orders yet.</p>
        </c:if>

        <c:forEach var="order" items="${orders}">
            <div class="card mb-3">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center mb-2">
                        <h5 class="mb-0">Order #${order.orderId}</h5>
                        <span class="badge ${order.orderStatus == 'CANCELLED' ? 'bg-danger' : 'bg-success'}" id="status-${order.orderId}">${order.orderStatus}</span>
                    </div>
                    <p class="text-muted mb-1">Placed on ${order.orderedAt}</p>
                    <ul class="mb-2">
                        <c:forEach var="desc" items="${order.itemDescriptions}">
                            <li>${desc}</li>
                        </c:forEach>
                    </ul>
                    <p class="fw-bold mb-0">Total: ₹${order.totalAmount}</p>
                    <c:if test="${order.orderStatus == 'PLACED'}">
                        <button class="btn btn-sm btn-outline-danger mt-2" onclick="cancelOrder(${order.orderId})" id="cancel-btn-${order.orderId}">Cancel Order</button>
                    </c:if>
                </div>
            </div>
        </c:forEach>
    </div>
    <script>
    function cancelOrder(orderId) {
        if (!confirm('Cancel this order?')) {
            return;
        }

        fetch('FrontController?action=cancelOrder&orderId=' + orderId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    const badge = document.getElementById('status-' + orderId);
                    badge.textContent = 'CANCELLED';
                    badge.classList.remove('bg-success');
                    badge.classList.add('bg-danger');
                    document.getElementById('cancel-btn-' + orderId).remove();
                } else {
                    alert('Could not cancel this order.');
                }
            });
    }
    </script>
</body>
</html>
