package com.unimart.dao;

import com.unimart.model.User;
import com.unimart.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    
    // authenticate user (Login)
    public User authenticateUser(String email, String password) {
        User user = null;
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "SELECT * FROM USERS WHERE EMAIL = ? AND PASSWORD = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("ID"));
                user.setEmail(rs.getString("EMAIL"));
                user.setPassword(rs.getString("PASSWORD"));
                user.setFullName(rs.getString("FULLNAME"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    public boolean registerUser(User user) {
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "INSERT INTO USERS (EMAIL, PASSWORD, FULLNAME) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getFullName());
            
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // get user details for profile page
    public User getUserByEmail(String email) {
        User user = null;
        try (Connection conn = DBConnection.createConnection()) {
            String sql = "SELECT * FROM USERS WHERE EMAIL = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                user = new User();
                user.setId(rs.getInt("ID"));
                user.setEmail(rs.getString("EMAIL"));
                user.setPassword(rs.getString("PASSWORD"));
                user.setFullName(rs.getString("FULLNAME"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return user;
    }
    
    // update user profile
    public boolean updateUser(User user) {
        try (Connection conn = DBConnection.createConnection()) {
            String sql;
            if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
                sql = "UPDATE USERS SET FULLNAME = ? WHERE EMAIL = ?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, user.getFullName());
                pstmt.setString(2, user.getEmail());
                return pstmt.executeUpdate() > 0;
            } else {
                sql = "UPDATE USERS SET FULLNAME = ?, PASSWORD = ? WHERE EMAIL = ?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, user.getFullName());
                pstmt.setString(2, user.getPassword());
                pstmt.setString(3, user.getEmail());
                return pstmt.executeUpdate() > 0;
            }
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}