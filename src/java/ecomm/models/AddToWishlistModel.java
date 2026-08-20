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

public class AddToWishlistModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String result = "ERROR";

        try {
            Integer buyerId = (Integer) request.getSession().getAttribute("buyerId");

            if (buyerId == null) {
                result = "NOT_LOGGED_IN";
            } else {
                int productId = Integer.parseInt(request.getParameter("productId"));

                try (Connection conn = DbConnection.getConnection()) {
                    // UNIQUE constraint prevents duplicate wishlist entries;
                    // if it already exists, just treat it as already-added (still a success from the user's view)
                    String sql = "INSERT IGNORE INTO wishlist (buyer_id, product_id) VALUES (?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setInt(1, buyerId);
                    stmt.setInt(2, productId);
                    stmt.executeUpdate();
                    result = "SUCCESS";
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
