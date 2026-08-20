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

public class OrderHistoryModel implements Model {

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

        List<OrderSummary> orders = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection()) {
            String sql = "SELECT order_id, total_amount, order_status, ordered_at "
                       + "FROM orders WHERE buyer_id = ? ORDER BY ordered_at DESC";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, buyerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                OrderSummary order = new OrderSummary();
                order.setOrderId(rs.getInt("order_id"));
                order.setTotalAmount(rs.getBigDecimal("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderedAt(rs.getTimestamp("ordered_at"));

                // Fetch items belonging to this order
                String itemSql = "SELECT product_name, price, quantity FROM order_items WHERE order_id = ?";
                PreparedStatement itemStmt = conn.prepareStatement(itemSql);
                itemStmt.setInt(1, order.getOrderId());
                ResultSet itemRs = itemStmt.executeQuery();

                List<String> itemDescriptions = new ArrayList<>();
                while (itemRs.next()) {
                    itemDescriptions.add(itemRs.getString("product_name") + " x" + itemRs.getInt("quantity"));
                }
                order.setItemDescriptions(itemDescriptions);

                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("orders", orders);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("orders.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
