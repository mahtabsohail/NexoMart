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
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author mahtab
 */

public class SellerSignInModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String email = request.getParameter("email");
        String rawPassword = request.getParameter("password");
        String status;
        int sellerId = -1;

        try (Connection conn = DbConnection.getConnection()) {

            String sql = "SELECT seller_id, password, is_verified FROM sellers WHERE email = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                status = "NO_ACCOUNT";
            } else if (!rs.getBoolean("is_verified")) {
                status = "NOT_VERIFIED";
            } else if (!BCrypt.checkpw(rawPassword, rs.getString("password"))) {
                status = "WRONG_PASSWORD";
            } else {
                status = "SUCCESS";
                sellerId = rs.getInt("seller_id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            status = "DB_ERROR";
        }

        try {
            if ("SUCCESS".equals(status)) {
                request.getSession().setAttribute("sellerId", sellerId);
                request.getSession().setAttribute("email", email);
                response.sendRedirect("seller.jsp");
            } else {
                request.setAttribute("loginStatus", status);
                RequestDispatcher rd = request.getRequestDispatcher("sellersignin.jsp");
                rd.forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
