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

public class AddToCartModel implements Model {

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
                    // If this buyer already has this product in cart, increment quantity.
                    // Otherwise insert a new row with quantity 1.
                    String sql = "INSERT INTO cart (buyer_id, product_id, quantity) VALUES (?, ?, 1) "
                               + "ON DUPLICATE KEY UPDATE quantity = quantity + 1";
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
