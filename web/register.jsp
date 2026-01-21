<%-- 
    Document   : register
    Created on : Jan 4, 2026, 9:54:44 PM
    Author     : adaam
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - UniMart</title>
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/images/unimartlogo.png">
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Kumbh+Sans:wght@100..900&family=Oswald:wght@200..700&family=Quicksand:wght@300..700&display=swap" rel="stylesheet">
</head>
<body class="auth-body">

    <div class="auth-wrapper">
        <div class="auth-card">
            <div class="auth-logo">
                <img src="${pageContext.request.contextPath}/assets/images/unimartlogo.png" alt="UniMart Logo" class="auth-logo-icon">
                <h2>UniMart</h2>
            </div>

            <% if ("exists".equals(request.getParameter("error"))) { %>
                <p style="color: red; margin-bottom: 15px; font-weight: bold;">Email already exists. Try logging in.</p>
            <% } %>

            <form action="auth" method="POST">
                <input type="hidden" name="action" value="register">
                
                <div class="input-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" placeholder="student@uitm.edu.my" required>
                </div>

                <div class="input-group">
                    <label for="username">Full Name</label>
                    <input type="text" id="username" name="fullname" placeholder="e.g. Abu Bakaq" required>
                </div>

                <div class="input-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" placeholder="Create password" required>
                </div>

                <button type="submit" class="btn-auth">Register</button>
            </form>

            <div class="auth-footer">
                <a href="login.jsp">Already have an account? Login</a>
            </div>
        </div>
    </div>

</body>
</html>