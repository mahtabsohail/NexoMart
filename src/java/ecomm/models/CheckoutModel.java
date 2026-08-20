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
import java.sql.Statement;

/**
 *
 * @author mahtab
 */

public class CheckoutModel implements Model {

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

        String status = "SUCCESS";
        int newOrderId = -1;

        try (Connection conn = DbConnection.getConnection()) {

            // 1. Fetch all cart items for this buyer
            String cartSql = "SELECT c.product_id, c.quantity, p.product_name, p.price "
                            + "FROM cart c JOIN products p ON c.product_id = p.product_id "
                            + "WHERE c.buyer_id = ?";
            PreparedStatement cartStmt = conn.prepareStatement(cartSql);
            cartStmt.setInt(1, buyerId);
            ResultSet cartRs = cartStmt.executeQuery();

            BigDecimal total = BigDecimal.ZERO;
            java.util.List<Object[]> items = new java.util.ArrayList<>();

            while (cartRs.next()) {
                int productId = cartRs.getInt("product_id");
                int quantity = cartRs.getInt("quantity");
                String productName = cartRs.getString("product_name");
                BigDecimal price = cartRs.getBigDecimal("price");

                total = total.add(price.multiply(new BigDecimal(quantity)));
                items.add(new Object[]{productId, quantity, productName, price});
            }

            if (items.isEmpty()) {
                status = "EMPTY_CART";
            } else {
                // 2. Create the order
                String orderSql = "INSERT INTO orders (buyer_id, total_amount) VALUES (?, ?)";
                PreparedStatement orderStmt = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
                orderStmt.setInt(1, buyerId);
                orderStmt.setBigDecimal(2, total);
                orderStmt.executeUpdate();

                ResultSet keys = orderStmt.getGeneratedKeys();
                if (keys.next()) {
                    newOrderId = keys.getInt(1);
                }

                // 3. Insert each cart item as an order_item (snapshot of name/price at time of order)
                String itemSql = "INSERT INTO order_items (order_id, product_id, product_name, price, quantity) VALUES (?, ?, ?, ?, ?)";
                for (Object[] item : items) {
                    PreparedStatement itemStmt = conn.prepareStatement(itemSql);
                    itemStmt.setInt(1, newOrderId);
                    itemStmt.setInt(2, (int) item[0]);
                    itemStmt.setString(3, (String) item[2]);
                    itemStmt.setBigDecimal(4, (BigDecimal) item[3]);
                    itemStmt.setInt(5, (int) item[1]);
                    itemStmt.executeUpdate();
                }

                // 4. Clear the buyer's cart
                String clearCartSql = "DELETE FROM cart WHERE buyer_id = ?";
                PreparedStatement clearStmt = conn.prepareStatement(clearCartSql);
                clearStmt.setInt(1, buyerId);
                clearStmt.executeUpdate();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            status = "ERROR";
        }

        request.setAttribute("checkoutStatus", status);
        request.setAttribute("orderId", newOrderId);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("orderconfirmation.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
