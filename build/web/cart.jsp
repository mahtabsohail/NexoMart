<%-- 
    Document   : cart
    Created on : Aug 19, 2026, 4:24:51 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Cart - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="container mt-4" id="cartContainer">
        <h2 class="mb-4">My Cart</h2>

        <c:if test="${empty cartItems}">
            <p class="text-muted">Your cart is empty. <a href="FrontController?action=viewProducts">Browse products</a> to add something.</p>
        </c:if>

        <c:if test="${not empty cartItems}">
            <c:forEach var="item" items="${cartItems}">
                <div class="card mb-3" id="cart-item-${item.cartId}" data-line-total="${item.lineTotal}">
                    <div class="card-body d-flex align-items-center justify-content-between flex-wrap">
                        <div class="d-flex align-items-center" style="gap:15px;">
                            <c:if test="${not empty item.imageBase64}">
                                <c:choose>
                                    <c:when test="${fn:startsWith(item.imageBase64, 'http')}">
                                        <img src="${item.imageBase64}" style="width:70px; height:70px; object-fit:contain; border:1px solid #e0e0e0; border-radius:6px; padding:5px;" />
                                    </c:when>
                                    <c:otherwise>
                                        <img src="data:image/jpeg;base64,${item.imageBase64}" style="width:70px; height:70px; object-fit:contain; border:1px solid #e0e0e0; border-radius:6px; padding:5px;" />
                                    </c:otherwise>
                                </c:choose>
                            </c:if>
                            <div>
                                <h5 class="mb-1">${item.productName}</h5>
                                <p class="mb-0 text-muted">₹${item.price} × ${item.quantity} = <b>₹${item.lineTotal}</b></p>
                            </div>
                        </div>
                        <button class="btn btn-sm btn-outline-danger" onclick="removeFromCart(${item.cartId})">Remove</button>
                    </div>
                </div>
            </c:forEach>

            <div class="text-end mt-4">
                <h4>Grand Total: ₹<span id="grandTotal">${grandTotal}</span></h4>
                <a href="FrontController?action=viewProducts" class="btn btn-outline-primary">Continue Shopping</a>
                <a href="FrontController?action=checkout" class="btn btn-primary">Proceed to Checkout</a>
            </div>
        </c:if>
    </div>

    <script>
        function removeFromCart(cartId) {
            fetch('FrontController?action=removeFromCart&cartId=' + cartId)
                .then(response => response.text())
                .then(result => {
                    if (result.trim() === 'SUCCESS') {
                        const itemDiv = document.getElementById('cart-item-' + cartId);
                        const lineTotal = parseFloat(itemDiv.getAttribute('data-line-total'));

                        const grandTotalSpan = document.getElementById('grandTotal');
                        const currentTotal = parseFloat(grandTotalSpan.textContent);
                        const newTotal = currentTotal - lineTotal;
                        grandTotalSpan.textContent = newTotal.toFixed(2);

                        itemDiv.remove();
                    } else {
                        alert('Failed to remove item.');
                    }
                });
        }
    </script>
</body>
</html>
