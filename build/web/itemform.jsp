<%@page import="com.unimart.dao.ItemDAO"%>
<%@page import="com.unimart.model.Item"%>
<%@include file="includes/header.jsp" %>

<%
    // check whether user nak edit atau add(sell)
    String idStr = request.getParameter("id");
    Item item = null;
    String action = "add";
    String title = "List an Item";
    String btnText = "Post Listing";

    if (idStr != null) {
        ItemDAO dao = new ItemDAO();
        item = dao.getItemById(Integer.parseInt(idStr));
        if (item != null) {
            action = "update";
            title = "Edit Listing";
            btnText = "Save Changes";
        }
    }
%>

<div class="container">
    <div class="sell-container">
        <h1 class="page-title"><%= title %></h1>
        
        <form action="item" method="POST" class="sell-form" enctype="multipart/form-data">
            <input type="hidden" name="action" value="<%= action %>">
            <% if(item != null) { %>
                <input type="hidden" name="id" value="<%= item.getId() %>">
            <% } %>

            <% if (item == null) { %>
            <div class="image-upload-box" style="margin-bottom: 25px;">
                <label for="imageUpload" class="upload-label">
                    <i class="fas fa-cloud-upload-alt"></i>
                    <p>Click to upload photo</p>
                </label>
                <input type="file" id="imageUpload" name="image" accept="image/*" required>
            </div>
            <% } else { %>
                <p style="margin-bottom: 20px; color: #666;">* Image can't be edited.</p>
            <% } %>

            <div class="input-group">
                <label>Product Title</label>
                <input type="text" name="name" value="<%= (item!=null)?item.getName():"" %>" required>
            </div>

            <div class="row-2-col">
                <div class="input-group">
                    <label>Price (RM)</label>
                    <input type="number" step="0.01" name="price" value="<%= (item!=null)?item.getPrice():"" %>" required>
                </div>
                <div class="input-group">
                    <label>Category</label>
                    <select name="category">
                        <option value="Electronics">Electronics</option>
                        <option value="Books">Books</option>
                        <option value="Furniture">Furniture</option>
                        <option value="Other">Other</option>
                    </select>
                </div>
            </div>

            <div class="input-group">
                <label>Condition</label>
                <select name="condition">
                    <option value="New">New</option>
                    <option value="Used">Used</option>
                </select>
            </div>

            <div class="form-actions">
                <a href="index.jsp" class="btn-cancel">Cancel</a>
                <button type="submit" class="btn-submit-listing"><%= btnText %></button>
            </div>
        </form>
    </div>
</div>

<%@include file="includes/footer.jsp" %>