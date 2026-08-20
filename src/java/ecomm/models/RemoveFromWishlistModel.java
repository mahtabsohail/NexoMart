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

public class RemoveFromWishlistModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String result = "ERROR";

        try {
            Integer buyerId = (Integer) request.getSession().getAttribute("buyerId");

            if (buyerId != null) {
                int wishlistId = Integer.parseInt(request.getParameter("wishlistId"));

                try (Connection conn = DbConnection.getConnection()) {
                    String sql = "DELETE FROM wishlist WHERE wishlist_id = ? AND buyer_id = ?";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setInt(1, wishlistId);
                    stmt.setInt(2, buyerId);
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
