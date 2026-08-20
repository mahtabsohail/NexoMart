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

public class CancelOrderModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String result = "ERROR";

        try {
            Integer buyerId = (Integer) request.getSession().getAttribute("buyerId");

            if (buyerId != null) {
                int orderId = Integer.parseInt(request.getParameter("orderId"));

                try (Connection conn = DbConnection.getConnection()) {
                    // Only allow cancelling if the order belongs to this buyer
                    // and is still in PLACED status (not already cancelled/shipped)
                    String checkSql = "SELECT order_status FROM orders WHERE order_id = ? AND buyer_id = ?";
                    PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                    checkStmt.setInt(1, orderId);
                    checkStmt.setInt(2, buyerId);
                    java.sql.ResultSet rs = checkStmt.executeQuery();

                    if (rs.next()) {
                        String currentStatus = rs.getString("order_status");
                        if ("PLACED".equals(currentStatus)) {
                            String updateSql = "UPDATE orders SET order_status = 'CANCELLED' WHERE order_id = ? AND buyer_id = ?";
                            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                            updateStmt.setInt(1, orderId);
                            updateStmt.setInt(2, buyerId);
                            updateStmt.executeUpdate();
                            result = "SUCCESS";
                        } else {
                            result = "ALREADY_" + currentStatus;
                        }
                    } else {
                        result = "NOT_FOUND";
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
