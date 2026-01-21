package com.unimart.controller;

import com.unimart.dao.CartDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Random;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    private CartDAO cartDAO;

    @Override
    public void init() {
        cartDAO = new CartDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String idStr = request.getParameter("id");
        
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("user_email");

        if (email == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if ("add".equals(action) && idStr != null) {
            cartDAO.addToCart(email, Integer.parseInt(idStr));
            response.sendRedirect("cart.jsp");
            
        } else if ("remove".equals(action) && idStr != null) {
            cartDAO.removeFromCart(Integer.parseInt(idStr));
            response.sendRedirect("cart.jsp");
            
        } else if ("checkout".equals(action)) {
            boolean success = cartDAO.checkout(email);
            if (success) {
                
                java.util.Random rnd = new java.util.Random();
                int simpleRef = 100000000 + rnd.nextInt(900000000);
                
                session.setAttribute("receipt_ref", String.valueOf(simpleRef));
                
                response.sendRedirect("receipt.jsp");
            } else {
                response.sendRedirect("cart.jsp?error=checkout_failed");
            }
        }
    }
}