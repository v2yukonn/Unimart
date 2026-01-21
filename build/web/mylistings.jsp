<%@page import="java.util.List"%>
<%@page import="com.unimart.dao.ItemDAO"%>
<%@page import="com.unimart.model.Item"%>
<%@include file="includes/header.jsp" %>

<%
    if (currentUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    ItemDAO dao = new ItemDAO();
    List<Item> myList = dao.getItemsBySeller(userName);
%>

<div class="container">
    <div class="listings-container">
        <div class="listings-header-row">
            <h2>My Listings</h2>
            <a href="itemform.jsp" class="btn-add-new">
                <i class="fas fa-plus"></i> Add New
            </a>
        </div>

        <% if (myList.isEmpty()) { %>
            <div style="text-align: center; padding: 40px; color: #888;">
                <p>You haven't listed anything yet.</p>
            </div>
        <% } %>

        <% for (Item item : myList) { %>
        <div class="listing-item">
            <div class="listing-image-placeholder">
                <% if(item.getImageUrl() != null && !item.getImageUrl().equals("null")) { %>
                    <img src="<%= item.getImageUrl() %>" style="width:100%; height:100%; object-fit:cover; border-radius:8px;">
                <% } else { %>
                    <i class="far fa-image"></i>
                <% } %>
            </div>
            <div class="listing-details">
                <h3><%= item.getName() %></h3>
                <div class="listing-meta">
                    <span class="price">RM <%= String.format("%.2f", item.getPrice()) %></span>
                    <span class="status-badge <%= "Sold".equals(item.getStatus()) ? "status-sold" : "status-available" %>">
                        <%= item.getStatus() %>
                    </span>
                </div>
            </div>
            
            <div class="listing-actions">
                <% if (!"Sold".equals(item.getStatus())) { %>
                    <a href="itemform.jsp?id=<%= item.getId() %>" class="action-btn" title="Edit">
                        <i class="fas fa-pen"></i>
                    </a>
                    <a href="item?action=delete&id=<%= item.getId() %>" class="action-btn delete" onclick="return confirm('Delete this?');">
                        <i class="fas fa-trash"></i>
                    </a>
                <% } else { %>
                    <button class="action-btn" disabled><i class="fas fa-lock"></i></button>
                <% } %>
            </div>
        </div>
        <% } %>
    </div>
</div>

<%@include file="includes/footer.jsp" %>