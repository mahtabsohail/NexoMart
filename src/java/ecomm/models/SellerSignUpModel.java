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
import java.sql.SQLException;
import java.util.UUID;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author mahtab
 */

public class SellerSignUpModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String businessName = request.getParameter("businessName");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String rawPassword = request.getParameter("password");

        String resultMessage;

        try (Connection conn = DbConnection.getConnection()) {

            String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());
            String token = UUID.randomUUID().toString();

            String sql = "INSERT INTO sellers (business_name, full_name, email, password, verification_token) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, businessName);
            stmt.setString(2, fullName);
            stmt.setString(3, email);
            stmt.setString(4, hashedPassword);
            stmt.setString(5, token);
            stmt.executeUpdate();

            String baseUrl = request.getRequestURL().toString().replace(request.getRequestURI(), request.getContextPath());
            String verifyLink = baseUrl + "/FrontController?action=verifySeller&token=" + token;

            boolean sent = MailSender.sendVerificationEmail(email, verifyLink);
            resultMessage = sent ? "SUCCESS" : "SIGNUP_OK_EMAIL_FAILED";

        } catch (SQLException e) {
            e.printStackTrace();
            if (e.getMessage() != null && e.getMessage().contains("Duplicate entry")) {
                resultMessage = "EMAIL_ALREADY_EXISTS";
            } else {
                resultMessage = "DB_ERROR";
            }
        }

        request.setAttribute("result", resultMessage);
        try {
            RequestDispatcher rd = request.getRequestDispatcher("signedup.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
