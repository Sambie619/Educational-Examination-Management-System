package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class ExamDetailsDAO {

    public void addExam(int examModeId, int batchId,
                        String examName, Date examDate) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "INSERT INTO exam_details " +
                "(exam_mode_id, batch_id, exam_det_name, exam_date) " +
                "VALUES (?, ?, ?, ?)");
            ps.setInt(1, examModeId);
            ps.setInt(2, batchId);
            ps.setString(3, examName);
            ps.setDate(4, examDate);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllExams() {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            rs = con.prepareStatement(
                "SELECT ed.*, em.exam_mode_name, b.batch_name " +
                "FROM exam_details ed " +
                "JOIN exam_mode em ON ed.exam_mode_id = em.exam_mode_id " +
                "JOIN batch b ON ed.batch_id = b.batch_id"
            ).executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
}

