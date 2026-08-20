<%-- 
    Document   : productdetails
    Created on : Aug 20, 2026, 3:38:37 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<%
    boolean isBuyer = (session.getAttribute("buyerId") != null);
    request.setAttribute("isBuyer", isBuyer);
%>
<!DOCTYPE html>
<html>
<head>
    <title>${product.productName} - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="container mt-4">
        <div class="row">
            <div class="col-md-5">
                <c:if test="${not empty product.imageBase64}">
                    <c:choose>
                        <c:when test="${fn:startsWith(product.imageBase64, 'http')}">
                            <img src="${product.imageBase64}" style="width:100%; max-height:350px; object-fit:contain; border:1px solid #e0e0e0; border-radius:8px; padding:10px; background:#f8f9fa;" />
                        </c:when>
                        <c:otherwise>
                            <img src="data:image/jpeg;base64,${product.imageBase64}" style="width:100%; max-height:350px; object-fit:contain; border:1px solid #e0e0e0; border-radius:8px; padding:10px; background:#f8f9fa;" />
                        </c:otherwise>
                    </c:choose>
                </c:if>
            </div>
            <div class="col-md-7">
                <h2>${product.productName}</h2>
                <p class="text-muted">${product.categoryName} &gt; ${product.subcategoryName}</p>

                <c:if test="${reviewCount > 0}">
                    <p>⭐ ${averageRating} / 5 (${reviewCount} review<c:if test="${reviewCount != 1}">s</c:if>)</p>
                </c:if>
                <c:if test="${reviewCount == 0}">
                    <p class="text-muted">No reviews yet</p>
                </c:if>

                <p>${product.description}</p>
                <h3 class="fw-bold">₹${product.price}</h3>

                <c:if test="${isBuyer}">
                    <button class="btn btn-success" onclick="addToCart(${product.productId})">Add to Cart</button>
                    <button class="btn btn-outline-secondary" onclick="addToWishlist(${product.productId})">♡ Wishlist</button>
                </c:if>
            </div>
        </div>

        <hr class="my-4"/>

        <h4>Reviews</h4>

        <c:if test="${isBuyer}">
            <div class="card mb-4" style="max-width:500px;">
                <div class="card-body">
                    <h6>Write a Review</h6>
                    <form action="FrontController" method="post">
                        <input type="hidden" name="action" value="submitReview" />
                        <input type="hidden" name="productId" value="${product.productId}" />

                        <label class="form-label">Rating:</label>
                        <select name="rating" class="form-select mb-2" required>
                            <option value="5">5 - Excellent</option>
                            <option value="4">4 - Good</option>
                            <option value="3">3 - Average</option>
                            <option value="2">2 - Poor</option>
                            <option value="1">1 - Terrible</option>
                        </select>

                        <label class="form-label">Comment:</label>
                        <textarea name="comment" class="form-control mb-2" rows="3"></textarea>

                        <button type="submit" class="btn btn-primary btn-sm">Submit Review</button>
                    </form>
                </div>
            </div>
        </c:if>

        <c:if test="${empty reviews}">
            <p class="text-muted">Be the first to review this product.</p>
        </c:if>

        <c:forEach var="r" items="${reviews}">
            <div class="card mb-2" style="max-width:600px;">
                <div class="card-body">
                    <div class="d-flex justify-content-between">
                        <b>${r.reviewerName}</b>
                        <span>⭐ ${r.rating}/5</span>
                    </div>
                    <p class="mb-1">${r.comment}</p>
                    <small class="text-muted">${r.reviewedAt}</small>
                </div>
            </div>
        </c:forEach>
    </div>

    <div id="toast" class="toast-notification">Added!</div>

    <script>
    function addToCart(productId) {
        fetch('FrontController?action=addToCart&productId=' + productId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    showToast('Added to cart!');
                } else if (result.trim() === 'NOT_LOGGED_IN') {
                    if (confirm('Please login to add items to cart. Go to login page now?')) {
                        window.location.href = 'login.jsp';
                    }
                }
            });
    }

    function addToWishlist(productId) {
        fetch('FrontController?action=addToWishlist&productId=' + productId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    showToast('Added to wishlist!');
                } else if (result.trim() === 'NOT_LOGGED_IN') {
                    if (confirm('Please login to use wishlist. Go to login page now?')) {
                        window.location.href = 'login.jsp';
                    }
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
