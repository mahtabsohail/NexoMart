<%-- 
    Document   : categories
    Created on : Aug 15, 2026, 8:34:19 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Categories - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
    <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>
    
    <div class="container mt-4">
        <h2 class="mb-4">Shop by Category</h2>

        <c:forEach var="cat" items="${categoryList}">
            <h4 class="mt-3">${cat.categoryName}</h4>
            <ul>
                <c:forEach var="sub" items="${subcategoryList}">
                    <c:if test="${sub.categoryId == cat.categoryId}">
                        <li>${sub.subcategoryName}</li>
                    </c:if>
                </c:forEach>
            </ul>
        </c:forEach>
    </div>
</body>
</html>
