<%-- 
    Document   : wishlist
    Created on : Aug 19, 2026, 4:57:48 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Wishlist - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="container mt-4">
        <h2 class="mb-4">My Wishlist</h2>

        <c:if test="${empty wishlistItems}">
            <p class="text-muted">Your wishlist is empty. <a href="FrontController?action=viewProducts">Browse products</a> to save something.</p>
        </c:if>

        <div class="row">
            <c:forEach var="item" items="${wishlistItems}">
                <div class="col-md-4 mb-4" id="wishlist-item-${item.wishlistId}">
                    <div class="card h-100">
                        <c:if test="${not empty item.imageBase64}">
                            <c:choose>
                                <c:when test="${fn:startsWith(item.imageBase64, 'http')}">
                                    <img src="${item.imageBase64}" class="card-img-top" style="height:200px; object-fit:contain; background:#f8f9fa; padding:10px; border:1px solid #e0e0e0;" />
                                </c:when>
                                <c:otherwise>
                                    <img src="data:image/jpeg;base64,${item.imageBase64}" class="card-img-top" style="height:200px; object-fit:contain; background:#f8f9fa; padding:10px; border:1px solid #e0e0e0;" />
                                </c:otherwise>
                            </c:choose>
                        </c:if>
                        <div class="card-body">
                            <h5 class="card-title">${item.productName}</h5>
                            <p class="fw-bold">₹${item.price}</p>
                            <button class="btn btn-sm btn-success" onclick="addToCartFromWishlist(${item.productId})">Add to Cart</button>
                            <button class="btn btn-sm btn-outline-danger" onclick="removeFromWishlist(${item.wishlistId})">Remove</button>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <div id="toast" class="toast-notification">Added to cart!</div>

    <script>
    function removeFromWishlist(wishlistId) {
        fetch('FrontController?action=removeFromWishlist&wishlistId=' + wishlistId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    document.getElementById('wishlist-item-' + wishlistId).remove();
                } else {
                    alert('Failed to remove item.');
                }
            });
    }

    function addToCartFromWishlist(productId) {
        fetch('FrontController?action=addToCart&productId=' + productId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    showToast('Added to cart!');
                } else {
                    alert('Something went wrong.');
                }
            });
    }

    function showToast(message) {
        const toast = document.getElementById('toast');
        toast.textContent = message;
        toast.classList.add('show');
        setTimeout(() => {
            toast.classList.remove('show');
        }, 2000);
    }
    </script>
</body>
</html>
