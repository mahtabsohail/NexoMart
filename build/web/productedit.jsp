<%-- 
    Document   : productedit
    Created on : Aug 16, 2026, 10:40:27 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Product - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="centered-form-wrapper">
        <div class="centered-form-box">
            <h2>Edit Product</h2>

            <form action="FrontController" method="post">
                <input type="hidden" name="action" value="updateProduct" />
                <input type="hidden" name="productId" value="${product.productId}" />

                <label>Product Name:</label>
                <input type="text" name="productName" value="${product.productName}" required />

                <label>Description:</label>
                <textarea name="description" rows="3">${product.description}</textarea>

                <label>Price:</label>
                <input type="number" step="0.01" name="price" value="${product.price}" required />

                <button type="submit" class="btn btn-primary">Update Product</button>
            </form>
        </div>
    </div>
</body>
</html>
