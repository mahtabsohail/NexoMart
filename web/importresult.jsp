<%-- 
    Document   : importresult
    Created on : Aug 17, 2026, 1:19:29 AM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Import Result - NexoMart</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>
    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>
    </div>

    <div class="centered-form-wrapper" style="min-height:60vh;">
        <div class="centered-form-box text-center">
            <h2>Import Complete</h2>
            <p>Fetched: ${totalFetched}</p>
            <p>Inserted: ${totalInserted}</p>
            <p>Skipped (duplicates): ${totalSkipped}</p>
            <a href="FrontController?action=viewProducts" class="btn btn-primary">View Products</a>
        </div>
    </div>
</body>
</html>
