# NexoMart 🛒

A full-stack e-commerce web platform built with Java, JSP, and Servlets, following the MVC (Model-View-Controller) architecture, backed by MySQL.

## Tech Stack

- **Backend:** Java, Servlets, JSP
- **Database:** MySQL (JDBC, PreparedStatement, JOINs, transactions)
- **Frontend:** HTML, CSS, Bootstrap 5, JavaScript, AJAX
- **Libraries:** jBCrypt (password hashing), Jakarta Mail (email verification), Gson (JSON parsing)
- **Server:** GlassFish

## Features

### Authentication & Authorization
- Buyer and Seller registration with email verification (via SMTP)
- Secure login with BCrypt password hashing
- Session-based authentication with logout
- Role-based authorization — only sellers can manage products, only buyers can shop

### Product Management (Complete CRUD)
- Sellers can upload products with images (stored as Base64)
- Two-level category/subcategory browsing, created dynamically
- Edit and delete products
- AJAX-powered delete (no page reload)
- Full product detail page with reviews

### Shopping Experience
- **Cart** — add/remove items, live quantity and total updates via AJAX
- **Wishlist** — save products for later, move items straight to cart
- **Checkout & Orders** — cart converts into an order (snapshotting product name/price at time of purchase); buyers can view order history and cancel orders still in "Placed" status
- **Search & Filter** — keyword search across product name/description, combined with category filtering
- **Reviews & Ratings** — buyers can rate and review products (1–5 stars); one review per buyer per product, with automatic average rating calculation

### External API Integration
- Imports product data from a public REST API (DummyJSON)
- Single reusable import model — pass any category via a URL parameter instead of duplicating code per category
- Dynamically maps API categories to the app's own category/subcategory schema, creating new categories automatically when needed
- Duplicate detection prevents re-importing the same product twice

### Database
- Relational schema with foreign keys across products, categories, subcategories, cart, wishlist, orders, order_items, and reviews
- JOIN queries throughout (e.g. product listings joined with category/subcategory names, order items joined with orders)
- Prepared statements everywhere to prevent SQL injection
- `UNIQUE` constraints used to enforce one-cart-entry-per-product, one-review-per-buyer-per-product, etc., with `ON DUPLICATE KEY UPDATE` used for clean upsert logic

## Architecture

The project follows a Front Controller MVC pattern:

```
Browser → FrontController (Servlet) → Model (business logic) → DbConnection (JDBC) → MySQL
                                              ↓
                                        JSP (View) → Browser
```

- **`FrontController.java`** — single servlet that routes all requests based on an `action` parameter
- **`Model` interface** — every business logic class implements a common `businessLogic()` method
- **Model classes** — `RegisterModel`, `LoginModel`, `EmailVerifier`, `ProductUploadModel`, `ProductLoadModel`, `ProductUpdateModel`, `ProductDeleteModel`, `ProductSearchModel`, `ProductDetailsModel`, `ProductImportModel`, `AddToCartModel`, `CartLoadModel`, `RemoveFromCartModel`, `AddToWishlistModel`, `WishlistLoadModel`, `RemoveFromWishlistModel`, `CheckoutModel`, `OrderHistoryModel`, `CancelOrderModel`, `SubmitReviewModel`, and their seller equivalents
- **JSP views** — render data passed via request attributes

## Setup Instructions

1. Clone the repository
2. Import into NetBeans (or your preferred Java EE IDE)
3. Create the MySQL database using the schema in `/sql/schema.sql`
4. Update database credentials in `DbConnection.java`
5. Update your Gmail app password in `MailSender.java` for email verification to work
6. Add required libraries to the project: MySQL Connector/J, jBCrypt, Jakarta Mail, Gson, JSTL
7. Deploy to GlassFish and run

## Screenshots

*(Add screenshots of your homepage, product listing, cart, and order history here)*

## Future Improvements

- Real payment gateway integration
- Admin panel for seller approval and product moderation
- Seller-side "My Listings" view
- Pagination for large product catalogs

## Author

Built by [Mahtab Alam] as a B.Tech final year project.
