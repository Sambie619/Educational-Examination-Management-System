package com.luminar.dao;

import com.luminar.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {

    public boolean isAlreadyRegistered(int staffId) {
        boolean exists = false;
        try {
            Connection con = DBUtil.getConnection();
            String sql = "SELECT * FROM login WHERE staff_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, staffId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }
    
    public boolean insertLogin(int staffId, String username, String password, String role) {
        boolean inserted = false;
        try {
            Connection con = DBUtil.getConnection();
            String sql = "INSERT INTO login (staff_id, login_username, login_password, login_role) " +
                         "VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, staffId);
            ps.setString(2, username);
            ps.setString(3, password); // later hash
            ps.setString(4, role);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                inserted = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return inserted;
    }
    
    public ResultSet validateLogin(String username, String password) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            String sql = "SELECT * FROM login WHERE login_username = ? AND login_password = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

}


