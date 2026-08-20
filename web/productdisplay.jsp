<%-- 
    Document   : productdisplay
    Created on : Aug 15, 2026, 11:08:46 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.functions" prefix="fn" %>

<%
    boolean isSeller = (session.getAttribute("sellerId") != null);
    boolean isBuyer = (session.getAttribute("buyerId") != null);
    request.setAttribute("isSeller", isSeller);
    request.setAttribute("isBuyer", isBuyer);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Products - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div id="toast" class="toast-notification">Added to cart!</div>
    
    <div class="container mt-4">
        <h2 class="mb-4">All Products</h2>

        <form action="FrontController" method="get" class="row g-2 mb-4">
            <input type="hidden" name="action" value="searchProducts" />
            <div class="col-md-6">
                <input type="text" name="keyword" class="form-control" placeholder="Search products..." value="${searchKeyword}" />
            </div>
            <div class="col-md-4">
                <select name="categoryId" class="form-select">
                    <option value="">All Categories</option>
                    <c:forEach var="cat" items="${categoryList}">
                        <option value="${cat.categoryId}" ${cat.categoryId == selectedCategoryId ? 'selected' : ''}>${cat.categoryName}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-2">
                <button type="submit" class="btn btn-primary w-100">Search</button>
            </div>
        </form>
        <div class="row" id="productGrid">
            <c:forEach var="p" items="${productList}">
                <div class="col-md-4 mb-4" id="product-${p.productId}">
                    <div class="card h-100">
                        <c:if test="${not empty p.imageBase64}">
                            <c:choose>
                                <c:when test="${fn:startsWith(p.imageBase64, 'http')}">
                                    <img src="${p.imageBase64}" class="card-img-top" style="height:200px; object-fit:contain; background:#f8f9fa; padding:10px;" />
                                </c:when>
                                <c:otherwise>
                                    <img src="data:image/jpeg;base64,${p.imageBase64}" class="card-img-top" style="height:200px; object-fit:contain; background:#f8f9fa; padding:10px; border:1px solid #e0e0e0;" />
                                </c:otherwise>
                            </c:choose>
                        </c:if>
                        <div class="card-body">
                            <h5 class="card-title">
                                <a href="FrontController?action=productDetails&productId=${p.productId}" style="text-decoration:none; color:inherit;">${p.productName}</a>
                            </h5>
                            <p class="text-muted small">${p.categoryName} &gt; ${p.subcategoryName}</p>
                            <p class="card-text">${p.description}</p>
                            <p class="fw-bold">₹${p.price}</p>

                            <c:if test="${isSeller}">
                                <a href="FrontController?action=showEditForm&productId=${p.productId}" class="btn btn-sm btn-primary">Edit</a>
                                <a href="#" class="btn btn-sm btn-danger" onclick="deleteProduct(${p.productId}); return false;">Delete</a>
                            </c:if>
                            <c:if test="${isBuyer}">
                                <button class="btn btn-sm btn-success" onclick="addToCart(${p.productId})">Add to Cart</button>
                                <button class="btn btn-sm btn-outline-secondary" onclick="addToWishlist(${p.productId})">♡ Wishlist</button>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>

    <script>
    function deleteProduct(productId) {
        if (!confirm('Delete this product?')) {
            return;
        }

        fetch('FrontController?action=deleteProduct&productId=' + productId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    document.getElementById('product-' + productId).remove();
                } else {
                    alert('Failed to delete product. Try again.');
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Something went wrong.');
            });
    }
    function addToCart(productId, buttonElement) {
        fetch('FrontController?action=addToCart&productId=' + productId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    showToast('Added to cart!');
                } else if (result.trim() === 'NOT_LOGGED_IN') {
                    alert('Please login as a buyer to add items to cart.');
                } else {
                    alert('Something went wrong. Try again.');
                }
            })
            .catch(error => {
                console.error('Error:', error);
                alert('Something went wrong.');
            });
    }
    function addToWishlist(productId) {
        fetch('FrontController?action=addToWishlist&productId=' + productId)
            .then(response => response.text())
            .then(result => {
                if (result.trim() === 'SUCCESS') {
                    showToast('Added to wishlist!');
                } else if (result.trim() === 'NOT_LOGGED_IN') {
                    alert('Please login as a buyer to use wishlist.');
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
