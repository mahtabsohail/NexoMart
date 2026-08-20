<%-- 
    Document   : index
    Created on : Aug 18, 2026, 8:01:54 PM
    Author     : mahtab
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>NexoMart - Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body>

    <!-- Fixed full-page background slideshow -->
    <div class="page-bg-slide active" style="background-image:url('images/books.jpg');"></div>
    <div class="page-bg-slide" style="background-image:url('images/clothes.jpg');"></div>
    <div class="page-bg-slide" style="background-image:url('images/jackets.jpg');"></div>
    <div class="page-bg-slide" style="background-image:url('images/mobiles.jpg');"></div>
    <div class="page-bg-overlay"></div>

    <div class="nexo-navbar">
        <a href="index.jsp" class="brand">🛒 NexoMart</a>

        <div class="dropdown">
            <button class="btn btn-light dropdown-toggle fw-bold" type="button" data-bs-toggle="dropdown">
                Login / Register
            </button>
            <ul class="dropdown-menu dropdown-menu-end">
                <li><h6 class="dropdown-header">Buyer</h6></li>
                <li><a class="dropdown-item" href="login.jsp">Buyer Login</a></li>
                <li><a class="dropdown-item" href="register.jsp">Buyer Register</a></li>
                <li><hr class="dropdown-divider"></li>
                <li><h6 class="dropdown-header">Seller</h6></li>
                <li><a class="dropdown-item" href="sellersignin.jsp">Seller Login</a></li>
                <li><a class="dropdown-item" href="sellersignup.jsp">Seller Register</a></li>
            </ul>
        </div>
    </div>

    <div class="hero-section hero-content">
        <h1 class="display-5">Welcome to NexoMart</h1>
        <p class="lead">A full-stack e-commerce platform built with Java, JSP &amp; MySQL</p>
        <a href="FrontController?action=viewProducts" class="btn btn-primary btn-lg mt-3">Browse All Products</a>
    </div>

    <div class="container py-5">
        <h3 class="mb-4 text-center">Get Started</h3>
        <div class="row g-4">
            <div class="col-md-3 col-6">
                <a href="FrontController?action=viewCategories" class="category-card">
                    <div style="font-size:32px;">📂</div>
                    <p class="mt-2 mb-0 fw-bold">Categories</p>
                </a>
            </div>
            <div class="col-md-3 col-6">
                <a href="FrontController?action=viewProducts" class="category-card">
                    <div style="font-size:32px;">🛍️</div>
                    <p class="mt-2 mb-0 fw-bold">All Products</p>
                </a>
            </div>
            <div class="col-md-3 col-6">
                <a href="sellersignin.jsp" class="category-card">
                    <div style="font-size:32px;">🏪</div>
                    <p class="mt-2 mb-0 fw-bold">Sell on NexoMart</p>
                </a>
            </div>
            <div class="col-md-3 col-6">
                <a href="register.jsp" class="category-card">
                    <div style="font-size:32px;">👤</div>
                    <p class="mt-2 mb-0 fw-bold">Create Account</p>
                </a>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        let currentSlide = 0;
        const slides = document.querySelectorAll('.page-bg-slide');

        function rotateSlides() {
            slides[currentSlide].classList.remove('active');
            currentSlide = (currentSlide + 1) % slides.length;
            slides[currentSlide].classList.add('active');
        }

        setInterval(rotateSlides, 3500);
    </script>
</body>
</html>
