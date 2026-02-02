package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class DepartmentDAO {

    public void addDepartment(String name) {
        try {
            Connection con = DBUtil.getConnection();
            String sql = "INSERT INTO department (dept_name) VALUES (?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllDepartments() {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM department");
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    
    public ResultSet getDepartmentById(int id) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM department WHERE dept_id = ?");
            ps.setInt(1, id);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public void updateDepartment(int id, String name) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
                con.prepareStatement(
                  "UPDATE department SET dept_name = ? WHERE dept_id = ?");
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
