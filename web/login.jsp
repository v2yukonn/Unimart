<%-- 
    Document   : login
    Created on : Jan 4, 2026, 2:40:26 AM
    Author     : adaam
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - UniMart</title>
    
    <link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/images/unimartlogo.png">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    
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

            <% if ("invalid".equals(request.getParameter("error"))) { %>
                <p style="color: red; margin-bottom: 15px; font-weight: bold;">Invalid email or password.</p>
            <% } %>
            <% if ("registered".equals(request.getParameter("success"))) { %>
                <p style="color: green; margin-bottom: 15px; font-weight: bold;">Account created! Please login.</p>
            <% } %>

            <form action="auth" method="POST">
                <input type="hidden" name="action" value="login">
                
                <div class="input-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" placeholder="name@uitm.edu.my" required>
                </div>

                <div class="input-group">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" placeholder="Enter password" required>
                </div>

                <button type="submit" class="btn-auth">Sign In</button>
            </form>

            <div class="auth-footer">
                <a href="register.jsp">Create a new account</a>
            </div>
        </div>
    </div>

</body>
</html>