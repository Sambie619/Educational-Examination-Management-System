package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class PassingCriteriaDAO {

    public void addCriteria(int score, String status) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "INSERT INTO passing_criteria " +
                "(pass_criteria_score, pass_criteria_status) VALUES (?, ?)");
            ps.setInt(1, score);
            ps.setString(2, status);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllCriteria() {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            rs = con.prepareStatement(
                "SELECT * FROM passing_criteria ORDER BY pass_criteria_score DESC"
            ).executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
}

