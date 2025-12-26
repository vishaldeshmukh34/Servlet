package com.student.dao;

import java.sql.*;
import com.student.db.DBConnect;
import com.student.model.User;

public class UserDAO {

    Connection conn;

    public UserDAO() {
        conn = DBConnect.getConn();
    }

    // Register User
    public boolean registerUser(User u) {
        boolean f = false;
        try {
            String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, u.getName());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPassword());
            int i = ps.executeUpdate();
            if(i==1) f=true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }

    // Login
    public User login(String email, String pass) {
        User u = null;
        try {
            String sql="SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                u = new User();
                u.setId(rs.getInt("id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return u;
    }
}
