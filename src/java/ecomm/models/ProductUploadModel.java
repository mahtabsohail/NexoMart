/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecomm.models;

import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Base64;

/**
 *
 * @author mahtab
 */

public class ProductUploadModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String status;

        try {
            String name = request.getParameter("productName");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            int subcategoryId = Integer.parseInt(request.getParameter("subcategoryId"));

            // Convert uploaded image file to Base64
            Part filePart = request.getPart("productImage");
            String imageBase64 = null;
            if (filePart != null && filePart.getSize() > 0) {
                InputStream inputStream = filePart.getInputStream();
                java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
                byte[] chunk = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(chunk)) != -1) {
                    buffer.write(chunk, 0, bytesRead);
                }
                byte[] imageBytes = buffer.toByteArray();
                imageBase64 = Base64.getEncoder().encodeToString(imageBytes);
            }

            try (Connection conn = DbConnection.getConnection()) {
                String sql = "INSERT INTO products (product_name, description, price, subcategory_id, image_base64) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setString(2, description);
                stmt.setBigDecimal(3, new java.math.BigDecimal(priceStr));
                stmt.setInt(4, subcategoryId);
                stmt.setString(5, imageBase64);
                stmt.executeUpdate();
                status = "SUCCESS";
            }

        } catch (SQLException | java.io.IOException | ServletException e) {
            e.printStackTrace();
            status = "ERROR";
        }

        request.setAttribute("uploadStatus", status);
        try {
            RequestDispatcher rd = request.getRequestDispatcher("productupload.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
