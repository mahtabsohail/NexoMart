/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecomm.models;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mahtab
 */

public class ProductDetailsModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        int productId = Integer.parseInt(request.getParameter("productId"));

        try (Connection conn = DbConnection.getConnection()) {

            // 1. Fetch the product itself
            String prodSql = "SELECT p.*, s.subcategory_name, c.category_name "
                            + "FROM products p "
                            + "JOIN subcategories s ON p.subcategory_id = s.subcategory_id "
                            + "JOIN categories c ON s.category_id = c.category_id "
                            + "WHERE p.product_id = ?";
            PreparedStatement prodStmt = conn.prepareStatement(prodSql);
            prodStmt.setInt(1, productId);
            ResultSet prodRs = prodStmt.executeQuery();

            if (prodRs.next()) {
                Product p = new Product();
                p.setProductId(prodRs.getInt("product_id"));
                p.setProductName(prodRs.getString("product_name"));
                p.setDescription(prodRs.getString("description"));
                p.setPrice(prodRs.getBigDecimal("price"));
                p.setSubcategoryId(prodRs.getInt("subcategory_id"));
                p.setImageBase64(prodRs.getString("image_base64"));
                p.setSubcategoryName(prodRs.getString("subcategory_name"));
                p.setCategoryName(prodRs.getString("category_name"));
                request.setAttribute("product", p);
            }

            // 2. Fetch all reviews for this product, with the reviewer's name
            List<ReviewItem> reviews = new ArrayList<>();
            String reviewSql = "SELECT r.rating, r.comment, r.reviewed_at, b.full_name "
                              + "FROM reviews r "
                              + "JOIN buyers b ON r.buyer_id = b.buyer_id "
                              + "WHERE r.product_id = ? ORDER BY r.reviewed_at DESC";
            PreparedStatement reviewStmt = conn.prepareStatement(reviewSql);
            reviewStmt.setInt(1, productId);
            ResultSet reviewRs = reviewStmt.executeQuery();

            int totalRating = 0;
            int reviewCount = 0;
            while (reviewRs.next()) {
                ReviewItem r = new ReviewItem();
                r.setReviewerName(reviewRs.getString("full_name"));
                r.setRating(reviewRs.getInt("rating"));
                r.setComment(reviewRs.getString("comment"));
                r.setReviewedAt(reviewRs.getTimestamp("reviewed_at"));
                reviews.add(r);

                totalRating += r.getRating();
                reviewCount++;
            }

            request.setAttribute("reviews", reviews);
            request.setAttribute("reviewCount", reviewCount);
            if (reviewCount > 0) {
                double avgRating = (double) totalRating / reviewCount;
                request.setAttribute("averageRating", Math.round(avgRating * 10.0) / 10.0);
            } else {
                request.setAttribute("averageRating", 0);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            RequestDispatcher rd = request.getRequestDispatcher("productdetails.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
