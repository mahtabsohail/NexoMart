/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ecomm.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;


/**
 *
 * @author mahtab
 */

public class ProductImportModel implements Model {

    // Cache: API category name -> our subcategory_id (avoids repeat DB lookups in the same run)
    private Map<String, Integer> categoryCache = new HashMap<>();

    @Override
    public void businessLogic(HttpServletRequest request, HttpServletResponse response) {

        int totalFetched = 0;
        int totalInserted = 0;
        int totalSkipped = 0;
        String status = "SUCCESS";

        // Bypass SSL certificate validation (needed for this JDK's outdated trust store)
        try {
            TrustManager[] trustAllCerts = new TrustManager[] {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return null; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) {}
                    public void checkServerTrusted(X509Certificate[] certs, String authType) {}
                }
            };
            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(null, trustAllCerts, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Connection dbConn = DbConnection.getConnection()) {

            // 1. Call the external API
            URL url = new URL("https://dummyjson.com/products?limit=20");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder responseBody = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                responseBody.append(line);
            }
            reader.close();

            // 2. Parse the JSON response
            JsonObject root = JsonParser.parseString(responseBody.toString()).getAsJsonObject();
            JsonArray productsArray = root.getAsJsonArray("products");
            totalFetched = productsArray.size();

            // 3. Loop through each product
            for (int i = 0; i < productsArray.size(); i++) {
                JsonObject product = productsArray.get(i).getAsJsonObject();

                String externalId = product.get("id").getAsString();
                String title = product.get("title").getAsString();
                String description = product.get("description").getAsString();
                double price = product.get("price").getAsDouble();
                String apiCategory = product.get("category").getAsString();
                String thumbnailUrl = product.has("thumbnail") ? product.get("thumbnail").getAsString() : null;

                // Get or create the matching subcategory for this API category
                int subcategoryId = getOrCreateSubcategory(dbConn, apiCategory);

                String sql = "INSERT INTO products (product_name, description, price, subcategory_id, external_api_id, image_base64) "
                            + "VALUES (?, ?, ?, ?, ?, ?)";
                PreparedStatement stmt = dbConn.prepareStatement(sql);
                stmt.setString(1, title);
                stmt.setString(2, description);
                stmt.setDouble(3, price);
                stmt.setInt(4, subcategoryId);
                stmt.setString(5, externalId);
                stmt.setString(6, thumbnailUrl);

                try {
                    stmt.executeUpdate();
                    totalInserted++;
                } catch (SQLException dupEx) {
                    // Duplicate external_api_id (UNIQUE constraint) -> already imported, skip it
                    totalSkipped++;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            status = "ERROR";
        }

        request.setAttribute("importStatus", status);
        request.setAttribute("totalFetched", totalFetched);
        request.setAttribute("totalInserted", totalInserted);
        request.setAttribute("totalSkipped", totalSkipped);

        try {
            RequestDispatcher rd = request.getRequestDispatcher("importresult.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the subcategory_id matching this API category name.
     * If no matching category/subcategory exists yet, creates one automatically.
     * Caches results in memory so we don't repeat DB lookups for the same category
     * within a single import run.
     */
    private int getOrCreateSubcategory(Connection conn, String apiCategoryRaw) throws SQLException {

        // Check the in-memory cache first
        if (categoryCache.containsKey(apiCategoryRaw)) {
            return categoryCache.get(apiCategoryRaw);
        }

        // Format nicely: "beauty" -> "Beauty", "mens-shirts" -> "Mens Shirts"
        String displayName = formatCategoryName(apiCategoryRaw);

        // 1. Check if a category with this name already exists
        Integer categoryId = null;
        String checkCatSql = "SELECT category_id FROM categories WHERE category_name = ?";
        PreparedStatement checkCatStmt = conn.prepareStatement(checkCatSql);
        checkCatStmt.setString(1, displayName);
        ResultSet catRs = checkCatStmt.executeQuery();
        if (catRs.next()) {
            categoryId = catRs.getInt("category_id");
        }

        // 2. If not, create it
        if (categoryId == null) {
            String insertCatSql = "INSERT INTO categories (category_name) VALUES (?)";
            PreparedStatement insertCatStmt = conn.prepareStatement(insertCatSql, PreparedStatement.RETURN_GENERATED_KEYS);
            insertCatStmt.setString(1, displayName);
            insertCatStmt.executeUpdate();
            ResultSet keys = insertCatStmt.getGeneratedKeys();
            if (keys.next()) {
                categoryId = keys.getInt(1);
            }
        }

        // 3. Check if a "General" subcategory exists under this category
        Integer subcategoryId = null;
        String checkSubSql = "SELECT subcategory_id FROM subcategories WHERE category_id = ? AND subcategory_name = 'General'";
        PreparedStatement checkSubStmt = conn.prepareStatement(checkSubSql);
        checkSubStmt.setInt(1, categoryId);
        ResultSet subRs = checkSubStmt.executeQuery();
        if (subRs.next()) {
            subcategoryId = subRs.getInt("subcategory_id");
        }

        // 4. If not, create it
        if (subcategoryId == null) {
            String insertSubSql = "INSERT INTO subcategories (subcategory_name, category_id) VALUES ('General', ?)";
            PreparedStatement insertSubStmt = conn.prepareStatement(insertSubSql, PreparedStatement.RETURN_GENERATED_KEYS);
            insertSubStmt.setInt(1, categoryId);
            insertSubStmt.executeUpdate();
            ResultSet keys = insertSubStmt.getGeneratedKeys();
            if (keys.next()) {
                subcategoryId = keys.getInt(1);
            }
        }

        // Cache it for the rest of this import run
        categoryCache.put(apiCategoryRaw, subcategoryId);
        return subcategoryId;
    }

    /**
     * Converts API category slugs like "mens-shirts" or "beauty" into
     * readable names like "Mens Shirts" or "Beauty".
     */
    private String formatCategoryName(String raw) {
        String[] words = raw.replace("-", " ").split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" ");
            }
        }
        return result.toString().trim();
    }
}
