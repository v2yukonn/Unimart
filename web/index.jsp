<%@page import="java.util.List"%>
<%@page import="com.unimart.dao.ItemDAO"%>
<%@page import="com.unimart.model.Item"%>
<%@include file="includes/header.jsp" %>

<%
    ItemDAO itemDAO = new ItemDAO();
    List<Item> items = itemDAO.getAllAvailableItems();
%>

<div class="search-container">
    <div class="search-wrapper">
        <input type="text" id="search-input" placeholder="Search items...">
        <i class="fas fa-search"></i>
    </div>
</div>

<div class="categories-header">
    <h2>All Items</h2>
    <div class="category-pills">
        <button class="pill active" onclick="setCategory('All')">All</button>
        <button class="pill inactive" onclick="setCategory('Electronics')">Electronics</button>
        <button class="pill inactive" onclick="setCategory('Books')">Books</button>
        <button class="pill inactive" onclick="setCategory('Furniture')">Furniture</button>
        <button class="pill inactive" onclick="setCategory('Other')">Other</button>
    </div>
</div>

<div id="items-grid" class="grid">
    </div>

<div id="empty-state" style="display:none; text-align:center; padding: 40px; color: #888;">
    <p>No items found.</p>
</div>

<script>
    let items = [
    <% for (Item item : items) { %>
        {
            id: <%= item.getId() %>,
            name: "<%= item.getName() %>",
            price: <%= item.getPrice() %>,
            category: "<%= item.getCategory() %>",
            condition: "<%= item.getCondition() %>",
            seller: "<%= item.getSeller() %>",
            image: "<%= item.getImageUrl() %>"
        },
    <% } %>
    ];
    
    function addToCart(itemId, event) {
        event.stopPropagation();
        // Redirect to CartServlet with action=add
        window.location.href = "cart?action=add&id=" + itemId;
    }
</script>

<%@include file="includes/footer.jsp" %>