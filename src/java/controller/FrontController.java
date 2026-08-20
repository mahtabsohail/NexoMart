/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import ecomm.models.Model;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import ecomm.models.RegisterModel;
import ecomm.models.EmailVerifier;
import ecomm.models.LoginModel;
import ecomm.models.ProductUploadModel;
import ecomm.models.ProductCategoryModel;
import jakarta.servlet.annotation.MultipartConfig;
import ecomm.models.ShowUploadFormModel;
import ecomm.models.ProductLoadModel;
import ecomm.models.SellerSignUpModel;
import ecomm.models.SellerEmailVerifier;
import ecomm.models.SellerSignInModel;
import ecomm.models.ProductUpdateModel;
import ecomm.models.ProductDeleteModel;
import ecomm.models.ProductEditFormModel;
import ecomm.models.ProductImportModel;
import ecomm.models.AddToCartModel;
import ecomm.models.CartLoadModel;
import ecomm.models.RemoveFromCartModel;
import ecomm.models.AddToWishlistModel;
import ecomm.models.WishlistLoadModel;
import ecomm.models.RemoveFromWishlistModel;
import ecomm.models.CheckoutModel;
import ecomm.models.OrderHistoryModel;
import ecomm.models.CancelOrderModel;
import ecomm.models.ProductSearchModel;
import ecomm.models.SubmitReviewModel;
import ecomm.models.ProductDetailsModel;

/**
 *
 * @author mahtab
 */

@MultipartConfig
@WebServlet(name = "FrontController", urlPatterns = {"/FrontController"})
public class FrontController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }

    private void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        
        java.util.Set<String> sellerOnlyActions = new java.util.HashSet<>(
            java.util.Arrays.asList("showUploadForm", "uploadProduct", "showEditForm", "updateProduct", "deleteProduct", "importProducts")
        );

        if (sellerOnlyActions.contains(action)) {
            Object sellerId = request.getSession().getAttribute("sellerId");
            if (sellerId == null) {
                request.setAttribute("error", "You must be logged in as a seller to do that.");
                request.getRequestDispatcher("sellersignin.jsp").forward(request, response);
                return;
            }
        }
        
        Model model = null;

        switch (action) {
            case "register":
                model = new RegisterModel();
                break;
            case "login":
                model = new LoginModel();
                break;
            case "verify":
                model = new EmailVerifier();
                break;
            case "viewCategories":
                model = new ProductCategoryModel();
                break;
            case "uploadProduct":
                model = new ProductUploadModel();
                break;
            case "showUploadForm":
                model = new ShowUploadFormModel();
                break;
            case "viewProducts":
                model = new ProductLoadModel();
                break;
            case "sellerRegister":
                model = new SellerSignUpModel();
                break;
            case "verifySeller":
                model = new SellerEmailVerifier();
                break;
            case "sellerLogin":
                model = new SellerSignInModel();
                break;
            case "updateProduct":
                model = new ProductUpdateModel();
                break;
            case "deleteProduct":
                model = new ProductDeleteModel();
                break;
            case "showEditForm":
                model = new ProductEditFormModel();
                break;
            case "importProducts":
                model = new ProductImportModel();
                break;
            case "addToCart":
                model = new AddToCartModel();
                break;
            case "viewCart":
                model = new CartLoadModel();
                break;
            case "removeFromCart":
                model = new RemoveFromCartModel();
                break;
            case "addToWishlist":
                model = new AddToWishlistModel();
                break;
            case "viewWishlist":
                model = new WishlistLoadModel();
                break;
            case "removeFromWishlist":
                model = new RemoveFromWishlistModel();
                break;
            case "checkout":
                model = new CheckoutModel();
                break;
            case "viewOrders":
                model = new OrderHistoryModel();
                break;
            case "cancelOrder":
                model = new CancelOrderModel();
                break;
            case "searchProducts":
                model = new ProductSearchModel();
                break;
            case "submitReview":
                model = new SubmitReviewModel();
                break;
            case "productDetails":
                model = new ProductDetailsModel();
                break;
            case "logout":
                request.getSession().invalidate();
                response.sendRedirect("login.jsp");
                return;
            default:
                request.getRequestDispatcher("invalidpage.jsp").forward(request, response);
                return;
        }

        if (model != null) {
            model.businessLogic(request, response);
        }
    }
}
