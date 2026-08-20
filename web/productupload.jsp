<%-- 
    Document   : productupload
    Created on : Aug 15, 2026, 10:48:14 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Upload Product - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="centered-form-wrapper">
        <div class="centered-form-box">
            <h2>Add a New Product</h2>

            <c:if test="${uploadStatus == 'SUCCESS'}">
                <p style="color:green;">Product uploaded successfully!</p>
            </c:if>
            <c:if test="${uploadStatus == 'ERROR'}">
                <p style="color:red;">Something went wrong. Please try again.</p>
            </c:if>

            <form action="FrontController" method="post" enctype="multipart/form-data">
                <input type="hidden" name="action" value="uploadProduct" />

                <label>Product Name:</label>
                <input type="text" name="productName" required />

                <label>Description:</label>
                <textarea name="description" rows="3"></textarea>

                <label>Price:</label>
                <input type="number" step="0.01" name="price" required />

                <label>Subcategory:</label>
                <select name="subcategoryId" required>
                    <c:forEach var="sub" items="${subcategoryList}">
                        <option value="${sub.subcategoryId}">${sub.subcategoryName}</option>
                    </c:forEach>
                </select>

                <label>Product Image:</label>
                <input type="file" name="productImage" accept="image/*" />

                <button type="submit" class="btn btn-primary">Upload Product</button>
            </form>
        </div>
    </div>
</body>
</html>
