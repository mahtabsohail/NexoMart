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

public class ProductSearchModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        String keyword = request.getParameter("keyword");
        String categoryIdParam = request.getParameter("categoryId");

        List<Product> productList = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection()) {

            StringBuilder sql = new StringBuilder(
                "SELECT p.*, s.subcategory_name, c.category_name, c.category_id "
              + "FROM products p "
              + "JOIN subcategories s ON p.subcategory_id = s.subcategory_id "
              + "JOIN categories c ON s.category_id = c.category_id "
              + "WHERE 1=1"
            );

            List<Object> params = new ArrayList<>();

            if (keyword != null && !keyword.trim().isEmpty()) {
                sql.append(" AND (p.product_name LIKE ? OR p.description LIKE ?)");
                String likePattern = "%" + keyword.trim() + "%";
                params.add(likePattern);
                params.add(likePattern);
            }

            if (categoryIdParam != null && !categoryIdParam.trim().isEmpty()) {
                sql.append(" AND c.category_id = ?");
                params.add(Integer.parseInt(categoryIdParam));
            }

            PreparedStatement stmt = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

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

            // Also load all categories, so the filter dropdown can be populated
            List<Category> categoryList = new ArrayList<>();
            String catSql = "SELECT * FROM categories ORDER BY category_name";
            PreparedStatement catStmt = conn.prepareStatement(catSql);
            ResultSet catRs = catStmt.executeQuery();
            while (catRs.next()) {
                categoryList.add(new Category(catRs.getInt("category_id"), catRs.getString("category_name")));
            }
            request.setAttribute("categoryList", categoryList);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("productList", productList);
        request.setAttribute("searchKeyword", keyword);
        request.setAttribute("selectedCategoryId", categoryIdParam);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("productdisplay.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
