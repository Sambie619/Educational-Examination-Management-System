package com.luminar.dao;

import com.luminar.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StaffDAO {

    public ResultSet getStaffByRollAndDept(String rollNo, int deptId) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            String sql = "SELECT * FROM staff WHERE staff_roll_no = ? AND dept_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, rollNo);
            ps.setInt(2, deptId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    
    public ResultSet getTrainers() {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT * FROM staff WHERE dept_id = 3"); // TRAINER
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

}

