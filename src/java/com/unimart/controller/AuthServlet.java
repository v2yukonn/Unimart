package com.unimart.controller;

import com.unimart.dao.UserDAO;
import com.unimart.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "AuthServlet", urlPatterns = {"/auth"})
public class AuthServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    // Handle GET requests (Logout)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if (action == null) action = "";

        switch (action) {
            case "logout":
                HttpSession session = request.getSession(false);
                if (session != null) {
                    session.invalidate(); // Kill session
                }
                response.sendRedirect("login.jsp");
                break;
            default:
                response.sendRedirect("login.jsp");
                break;
        }
    }

    // Handle POST requests (Login, Register, Update)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("login".equals(action)) {
            handleLogin(request, response);
        } else if ("register".equals(action)) {
            handleRegister(request, response);
        } else if ("update".equals(action)) {
            handleUpdate(request, response);
        } else {
            response.sendRedirect("login.jsp");
        }
    }

    private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        String pass = request.getParameter("password");
        
        User user = userDAO.authenticateUser(email, pass);
        
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user); // Save entire user object
            session.setAttribute("user_name", user.getFullName()); // Keep for compatibility
            session.setAttribute("user_email", user.getEmail());
            response.sendRedirect("index.jsp");
        } else {
            response.sendRedirect("login.jsp?error=invalid");
        }
    }

    private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        String pass = request.getParameter("password");
        String name = request.getParameter("fullname");
        
        User newUser = new User(email, pass, name);
        if (userDAO.registerUser(newUser)) {
            response.sendRedirect("login.jsp?success=registered");
        } else {
            response.sendRedirect("register.jsp?error=exists");
        }
    }

    private void handleUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String email = request.getParameter("email");
        String name = request.getParameter("fullname");
        String pass = request.getParameter("password");
        
        User user = new User();
        user.setEmail(email);
        user.setFullName(name);
        user.setPassword(pass);
        
        if (userDAO.updateUser(user)) {
            // Update session data
            HttpSession session = request.getSession();
            session.setAttribute("user_name", name);
            response.sendRedirect("profile.jsp?status=success");
        } else {
            response.sendRedirect("profile.jsp?status=error");
        }
    }
}