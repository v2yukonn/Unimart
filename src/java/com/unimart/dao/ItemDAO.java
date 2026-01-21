package com.unimart.dao;

import com.unimart.model.Item;
import com.unimart.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {

    // add new Item
    public boolean addItem(Item item) {
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "INSERT INTO ITEMS (NAME, PRICE, CATEGORY, CONDITION, SELLER, IMAGE_URL, STATUS) VALUES (?, ?, ?, ?, ?, ?, 'Available')";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, item.getName());
            pstmt.setDouble(2, item.getPrice());
            pstmt.setString(3, item.getCategory());
            pstmt.setString(4, item.getCondition());
            pstmt.setString(5, item.getSeller());
            pstmt.setString(6, item.getImageUrl());
            
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // get all avail items (Index Page)
    public List<Item> getAllAvailableItems() {
        List<Item> list = new ArrayList<>();
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "SELECT * FROM ITEMS WHERE STATUS = 'Available' OR STATUS IS NULL";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(extractItemFromResultSet(rs));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    // get utems by seller ("My Listings" Page)
    public List<Item> getItemsBySeller(String sellerName) {
        List<Item> list = new ArrayList<>();
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "SELECT * FROM ITEMS WHERE SELLER = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, sellerName);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(extractItemFromResultSet(rs));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    
    // get just one item (Edit Page)
    public Item getItemById(int id) {
        Item item = null;
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "SELECT * FROM ITEMS WHERE ID = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                item = extractItemFromResultSet(rs);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return item;
    }
    
    // update Item
    public boolean updateItem(Item item) {
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "UPDATE ITEMS SET NAME=?, PRICE=?, CATEGORY=?, CONDITION=? WHERE ID=? AND SELLER=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, item.getName());
            pstmt.setDouble(2, item.getPrice());
            pstmt.setString(3, item.getCategory());
            pstmt.setString(4, item.getCondition());
            pstmt.setInt(5, item.getId());
            pstmt.setString(6, item.getSeller());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
    
    // delete Item
    public boolean deleteItem(int id, String sellerName) {
        try (Connection conn = DBConnection.createConnection()) {
            String deleteCart = "DELETE FROM CART WHERE ITEM_ID = ?";
            PreparedStatement pstmt1 = conn.prepareStatement(deleteCart);
            pstmt1.setInt(1, id);
            pstmt1.executeUpdate();
            
            String deleteItem = "DELETE FROM ITEMS WHERE ID = ? AND SELLER = ?";
            PreparedStatement pstmt2 = conn.prepareStatement(deleteItem);
            pstmt2.setInt(1, id);
            pstmt2.setString(2, sellerName);
            return pstmt2.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    private Item extractItemFromResultSet(ResultSet rs) throws SQLException {
        Item item = new Item();
        item.setId(rs.getInt("ID"));
        item.setName(rs.getString("NAME"));
        item.setPrice(rs.getDouble("PRICE"));
        item.setCategory(rs.getString("CATEGORY"));
        item.setCondition(rs.getString("CONDITION"));
        item.setSeller(rs.getString("SELLER"));
        item.setImageUrl(rs.getString("IMAGE_URL"));
        item.setStatus(rs.getString("STATUS"));
        return item;
    }
}