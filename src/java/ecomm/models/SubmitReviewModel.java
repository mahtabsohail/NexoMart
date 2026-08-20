/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecomm.models;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author mahtab
 */

public class SubmitReviewModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String result = "ERROR";

        try {
            Integer buyerId = (Integer) request.getSession().getAttribute("buyerId");

            if (buyerId == null) {
                result = "NOT_LOGGED_IN";
            } else {
                int productId = Integer.parseInt(request.getParameter("productId"));
                int rating = Integer.parseInt(request.getParameter("rating"));
                String comment = request.getParameter("comment");

                if (rating < 1 || rating > 5) {
                    result = "INVALID_RATING";
                } else {
                    try (Connection conn = DbConnection.getConnection()) {
                        // If this buyer already reviewed this product, update their existing review
                        // instead of creating a duplicate (UNIQUE constraint would reject a second insert)
                        String sql = "INSERT INTO reviews (product_id, buyer_id, rating, comment) VALUES (?, ?, ?, ?) "
                                   + "ON DUPLICATE KEY UPDATE rating = VALUES(rating), comment = VALUES(comment), reviewed_at = CURRENT_TIMESTAMP";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setInt(1, productId);
                        stmt.setInt(2, buyerId);
                        stmt.setInt(3, rating);
                        stmt.setString(4, comment);
                        stmt.executeUpdate();
                        result = "SUCCESS";
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.print(result);
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
