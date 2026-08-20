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

public class ProductLoadModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        List<Product> productList = new ArrayList<>();
        List<Category> categoryList = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection()) {

            // Fetch all products with joined category/subcategory names
            String sql = "SELECT p.*, s.subcategory_name, c.category_name "
                       + "FROM products p "
                       + "JOIN subcategories s ON p.subcategory_id = s.subcategory_id "
                       + "JOIN categories c ON s.category_id = c.category_id";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getBigDecimal("price"));
                p.setSubcategoryId(rs.getInt("subcategory_id"));
                p.setImageBase64(rs.getString("image_base64"));
                p.setSubcategoryName(rs.getString("subcategory_name"));
                p.setCategoryName(rs.getString("category_name"));
                productList.add(p);
            }

            // Also fetch all categories, for the search/filter dropdown
            String catSql = "SELECT * FROM categories ORDER BY category_name";
            PreparedStatement catStmt = conn.prepareStatement(catSql);
            ResultSet catRs = catStmt.executeQuery();
            while (catRs.next()) {
                categoryList.add(new Category(catRs.getInt("category_id"), catRs.getString("category_name")));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("productList", productList);
        request.setAttribute("categoryList", categoryList);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("productdisplay.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
