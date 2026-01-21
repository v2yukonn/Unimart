package com.unimart.dao;

import com.unimart.model.CartItem;
import com.unimart.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {

    // add to Cart
    public boolean addToCart(String email, int itemId) {
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "INSERT INTO CART (USER_EMAIL, ITEM_ID) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            pstmt.setInt(2, itemId);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // get Cart Items (Joins CART with ITEMS table)
    public List<CartItem> getCartItems(String email) {
        List<CartItem> list = new ArrayList<>();
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "SELECT C.ID AS CART_ID, I.* FROM ITEMS I JOIN CART C ON I.ID = C.ITEM_ID WHERE C.USER_EMAIL = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                CartItem item = new CartItem();
                // set Cart specific ID
                item.setCartId(rs.getInt("CART_ID"));
                // set Item details
                item.setId(rs.getInt("ID"));
                item.setName(rs.getString("NAME"));
                item.setPrice(rs.getDouble("PRICE"));
                item.setCategory(rs.getString("CATEGORY"));
                item.setCondition(rs.getString("CONDITION"));
                item.setSeller(rs.getString("SELLER"));
                item.setImageUrl(rs.getString("IMAGE_URL"));
                item.setStatus(rs.getString("STATUS"));
                list.add(item);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // remove Single Item from Cart
    public boolean removeFromCart(int cartId) {
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "DELETE FROM CART WHERE ID = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, cartId);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    // MOCK CHECKOUT (Marks items as Sold, Clears Cart)
    public boolean checkout(String email) {
        Connection conn = null;
        try {
            conn = DBConnection.createConnection();
            conn.setAutoCommit(false); // start transaction

            // get all items in this user's cart
            String getItems = "SELECT ITEM_ID FROM CART WHERE USER_EMAIL = ?";
            PreparedStatement pstmt1 = conn.prepareStatement(getItems);
            pstmt1.setString(1, email);
            ResultSet rs = pstmt1.executeQuery();

            // mark them as 'Sold' in ITEMS table
            String updateSql = "UPDATE ITEMS SET STATUS = 'Sold' WHERE ID = ?";
            PreparedStatement pstmtUpdate = conn.prepareStatement(updateSql);
            
            while(rs.next()) {
                int itemId = rs.getInt("ITEM_ID");
                pstmtUpdate.setInt(1, itemId);
                pstmtUpdate.executeUpdate();
            }

            // delete from CART table
            String deleteSql = "DELETE FROM CART WHERE USER_EMAIL = ?";
            PreparedStatement pstmtDelete = conn.prepareStatement(deleteSql);
            pstmtDelete.setString(1, email);
            pstmtDelete.executeUpdate();

            conn.commit(); // Commit Transaction
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            try { if(conn != null) conn.rollback(); } catch(SQLException ex){}
            return false;
        } finally {
            try { if(conn != null) conn.close(); } catch(SQLException ex){}
        }
    }
}