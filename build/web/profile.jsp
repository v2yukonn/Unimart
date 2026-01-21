<%@include file="includes/header.jsp" %>

<%
    // Security Check
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<div class="container">
    
    <% if ("success".equals(request.getParameter("status"))) { %>
         <div style="max-width: 600px; margin: 0 auto 20px auto; background: #d4edda; color: #155724; padding: 15px; border-radius: 8px; text-align: center;">
             <i class="fas fa-check-circle"></i> Account updated successfully!
         </div>
    <% } else if ("error".equals(request.getParameter("status"))) { %>
         <div style="max-width: 600px; margin: 0 auto 20px auto; background: #f8d7da; color: #721c24; padding: 15px; border-radius: 8px; text-align: center;">
             <i class="fas fa-exclamation-circle"></i> Update failed. Please try again.
         </div>
    <% } %>

    <div class="sell-container" style="max-width: 600px;">
        <h1 class="page-title">Account Settings</h1>
        
        <form action="auth" method="POST" class="sell-form">
            <input type="hidden" name="action" value="update">

            <div class="form-section">
                <h3 style="margin-bottom: 20px; color: #333;">Profile Information</h3>
                
                <div class="input-group">
                    <label>Full Name</label>
                    <input type="text" name="fullname" value="<%= currentUser.getFullName() %>" required>
                </div>

                <div class="input-group">
                    <label>Email Address</label>
                    <input type="email" value="<%= currentUser.getEmail() %>" disabled style="background-color: #eee; cursor: not-allowed; color: #888;">
                    <input type="hidden" name="email" value="<%= currentUser.getEmail() %>">
                </div>
            </div>

            <hr style="border: 0; border-top: 1px solid #eee; margin: 30px 0;">

            <div class="form-section">
                <h3 style="margin-bottom: 20px; color: #333;">Change Password</h3>
                <div class="input-group">
                    <label>New Password</label>
                    <input type="password" name="password" placeholder="Leave blank to keep current password">
                </div>
            </div>

            <div class="form-actions">
                <a href="index.jsp" class="btn-cancel">Cancel</a>
                <button type="submit" class="btn-submit-listing">Save Changes</button>
            </div>
        </form>
    </div>
</div>

<%@include file="includes/footer.jsp" %>