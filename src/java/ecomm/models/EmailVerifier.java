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

/**
 *
 * @author mahtab
 */

public class EmailVerifier implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String token = request.getParameter("token");
        String status;

        try (Connection conn = DbConnection.getConnection()) {

            if (conn == null || token == null) {
                status = "INVALID_TOKEN";
            } else {

                String checkSql = "SELECT is_verified FROM buyers WHERE verification_token = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, token);
                ResultSet rs = checkStmt.executeQuery();

                if (!rs.next()) {
                    status = "INVALID_TOKEN";
                } else if (rs.getBoolean("is_verified")) {
                    status = "ALREADY_VERIFIED";
                } else {
                    String updateSql = "UPDATE buyers SET is_verified = TRUE WHERE verification_token = ?";
                    PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                    updateStmt.setString(1, token);
                    updateStmt.executeUpdate();
                    status = "VERIFIED";
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            status = "INVALID_TOKEN";
        }

        request.setAttribute("status", status);
        try {
            RequestDispatcher rd = request.getRequestDispatcher("verified.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
