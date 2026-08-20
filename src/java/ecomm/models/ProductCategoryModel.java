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

public class ProductCategoryModel implements Model {

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        List<Category> categoryList = new ArrayList<>();
        List<Subcategory> subcategoryList = new ArrayList<>();

        try (Connection conn = DbConnection.getConnection()) {

            // Fetch all categories
            String catSql = "SELECT * FROM categories";
            PreparedStatement catStmt = conn.prepareStatement(catSql);
            ResultSet catRs = catStmt.executeQuery();

            while (catRs.next()) {
                Category c = new Category(catRs.getInt("category_id"), catRs.getString("category_name"));
                categoryList.add(c);
            }

            // Fetch all subcategories
            String subSql = "SELECT * FROM subcategories";
            PreparedStatement subStmt = conn.prepareStatement(subSql);
            ResultSet subRs = subStmt.executeQuery();

            while (subRs.next()) {
                Subcategory s = new Subcategory(
                    subRs.getInt("subcategory_id"),
                    subRs.getString("subcategory_name"),
                    subRs.getInt("category_id")
                );
                subcategoryList.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("categoryList", categoryList);
        request.setAttribute("subcategoryList", subcategoryList);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("categories.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
