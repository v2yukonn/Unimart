<%@page import="com.unimart.model.CartItem"%>
<%@page import="java.util.List"%>
<%@page import="com.unimart.dao.CartDAO"%>
<%@include file="includes/header.jsp" %>

<%
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    CartDAO cartDAO = new CartDAO();
    List<CartItem> cartList = cartDAO.getCartItems(currentUser.getEmail());
    
    double total = 0;
    for(CartItem c : cartList) {
        total += c.getPrice();
    }
%>

<div class="container">
    <div class="cart-container">
        <h1 class="cart-header">My Cart</h1>

        <% if (cartList.isEmpty()) { %>
            <div style="text-align:center; padding: 40px; color: #888;">
                <i class="fas fa-shopping-basket" style="font-size: 3rem; margin-bottom: 10px;"></i>
                <p>Your cart is empty.</p>
            </div>
        <% } %>

        <% for (CartItem item : cartList) { %>
        <div class="cart-item">
            
            <% if (item.getImageUrl() != null && !item.getImageUrl().equals("null") && !item.getImageUrl().isEmpty()) { %>
                <div style="margin-right: 30px;">
                    <img src="${pageContext.request.contextPath}/<%= item.getImageUrl() %>" 
                         alt="Product Image" 
                         style="width: 120px; height: 120px; object-fit: cover; border-radius: 8px;">
                </div>
            <% } else { %>
                <div class="cart-image-placeholder"><i class="fas fa-image"></i></div>
            <% } %>

            <div class="cart-details">
                <h3><%= item.getName() %></h3>
                <p><%= item.getCondition() %></p>
                <a href="cart?action=remove&id=<%= item.getCartId() %>" style="color:red; font-size:0.8rem;">Remove</a>
            </div>
            <div class="cart-price">RM <%= String.format("%.2f", item.getPrice()) %></div>
        </div>
        <% } %>

        <div class="cart-footer">
            <div class="cart-summary">
                <span class="total-price">Total: RM <%= String.format("%.2f", total) %></span>
                <% if (!cartList.isEmpty()) { %>
                    <button class="btn-checkout" onclick="window.location.href='payment.jsp'">CHECKOUT</button>
                <% } %>
            </div>
        </div>
    </div>
</div>

<%@include file="includes/footer.jsp" %>