package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class ExamModeDAO {

    public void addExamMode(int deptId, String modeName) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "INSERT INTO exam_mode (dept_id, exam_mode_name) VALUES (?, ?)");
            ps.setInt(1, deptId);
            ps.setString(2, modeName);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllExamModes() {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            rs = con.prepareStatement(
                "SELECT em.*, d.dept_name FROM exam_mode em " +
                "JOIN department d ON em.dept_id = d.dept_id"
            ).executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
}

