/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecomm.models;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author mahtab
 */

public class ProductUpdateModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String status;

        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            String name = request.getParameter("productName");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");

            try (Connection conn = DbConnection.getConnection()) {
                String sql = "UPDATE products SET product_name = ?, description = ?, price = ? WHERE product_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setString(2, description);
                stmt.setBigDecimal(3, new java.math.BigDecimal(priceStr));
                stmt.setInt(4, productId);
                stmt.executeUpdate();
                status = "UPDATED";
            }

        } catch (SQLException e) {
            e.printStackTrace();
            status = "ERROR";
        }

        try {
            response.sendRedirect("FrontController?action=viewProducts");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
