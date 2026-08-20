/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecomm.models;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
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

public class CartLoadModel implements Model {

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

        List<CartItem> cartItems = new ArrayList<>();
        BigDecimal grandTotal = BigDecimal.ZERO;

        try (Connection conn = DbConnection.getConnection()) {
            String sql = "SELECT c.cart_id, c.quantity, p.product_id, p.product_name, p.price, p.image_base64 "
                       + "FROM cart c "
                       + "JOIN products p ON c.product_id = p.product_id "
                       + "WHERE c.buyer_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, buyerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CartItem item = new CartItem();
                item.setCartId(rs.getInt("cart_id"));
                item.setProductId(rs.getInt("product_id"));
                item.setProductName(rs.getString("product_name"));
                item.setPrice(rs.getBigDecimal("price"));
                item.setQuantity(rs.getInt("quantity"));
                item.setImageBase64(rs.getString("image_base64"));

                BigDecimal lineTotal = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
                item.setLineTotal(lineTotal);
                grandTotal = grandTotal.add(lineTotal);

                cartItems.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("grandTotal", grandTotal);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("cart.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
