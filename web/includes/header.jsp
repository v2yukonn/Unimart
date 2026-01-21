<%@page import="com.unimart.model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    // Get current user if logged in
    User currentUser = (User) session.getAttribute("user");
    String userName = (String) session.getAttribute("user_name");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>UniMart</title>
    <link rel="icon" type="image/png" href="assets/images/unimartlogo.png">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Kumbh+Sans:wght@100..900&display=swap" rel="stylesheet">
</head>
<body>

    <header>
        <a href="index.jsp" class="logo">
            <img src="assets/images/unimartlogo.png" alt="UniMart Logo" class="logo-icon"> UniMart
        </a>
        <div class="nav-right">
            <a href="itemform.jsp" class="btn-sell">
                <i class="fas fa-plus"></i> Sell Item
            </a>
            
            <% if (currentUser != null) { %>
                <a href="mylistings.jsp" class="nav-link"><i class="fas fa-list"></i> My Listings</a>
                <a href="cart.jsp" class="nav-link"><i class="fas fa-shopping-cart"></i> Cart</a>
                
                <div class="dropdown">
                    <a href="#" class="nav-link">
                        <i class="far fa-user"></i> <%= userName %>
                    </a>
                    <div class="dropdown-content">
                        <a href="profile.jsp"><i class="fas fa-cog"></i> Settings</a>
                        <a href="${pageContext.request.contextPath}/auth?action=logout" style="color: #e74c3c;">
                            <i class="fas fa-sign-out-alt"></i> Logout
                        </a>
                    </div>
                </div>
            <% } else { %>
                <a href="login.jsp" class="nav-link">Login</a>
                <a href="register.jsp" class="nav-link">Register</a>
            <% } %>
        </div>
    </header>
    
    <div class="container">