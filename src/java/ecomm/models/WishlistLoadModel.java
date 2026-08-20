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

public class WishlistLoadModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        Integer buyerId = (Integer) request.getSession().getAttribute("buyerId");

        if (buyerId == null) {
            try {
                response.sendRedirect("login.jsp");
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        List<WishlistItem> wishlistItems = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection()) {
            String sql = "SELECT w.wishlist_id, p.product_id, p.product_name, p.price, p.image_base64 "
                       + "FROM wishlist w "
                       + "JOIN products p ON w.product_id = p.product_id "
                       + "WHERE w.buyer_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, buyerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                WishlistItem item = new WishlistItem();
                item.setWishlistId(rs.getInt("wishlist_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setProductName(rs.getString("product_name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setImageBase64(rs.getString("image_base64"));
                wishlistItems.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("wishlistItems", wishlistItems);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("wishlist.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
