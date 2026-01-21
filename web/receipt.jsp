<%@include file="includes/header.jsp" %>

<%
    String ref = (String) session.getAttribute("receipt_ref");
    if (ref == null) response.sendRedirect("index.jsp");
%>

<div class="container" style="max-width:600px;">
    <div style="background:white; padding:40px; border-radius:12px; text-align:center; border-top: 5px solid #4CAF50; margin-top: 40px;">
        <i class="fas fa-check-circle" style="font-size: 4rem; color: #4CAF50; margin-bottom: 20px;"></i>
        
        <h1 style="font-size:1.8rem; margin-bottom: 10px;">Payment Successful!</h1>
        <p style="color:#666; margin-bottom:10px;">Your order has been placed.</p>
        
        <div style="background:#f8f9fa; padding:20px; border-radius:8px; text-align:left; margin-bottom:30px;">
            <p style="font-size: 1.1rem; margin-bottom: 10px; border-bottom: 1px solid #ddd; padding-bottom: 10px;">
                <strong>Ref ID:</strong> #<%= ref %>
            </p>
            <p style="font-size: 1rem;">
                <strong>Status:</strong> <span style="color:#4CAF50; font-weight:bold;">Paid via DuitNow</span>
            </p>
        </div>
        
        <a href="index.jsp" class="btn-sell" style="display:inline-block; background:#333; color:white; padding: 12px 30px; text-decoration: none; border-radius: 30px;">Back to Home</a>
    </div>
</div>

<%@include file="includes/footer.jsp" %>