package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class ScoreEntryDAO {

    public ResultSet getStudentsForScoring(int examId) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT s.student_id, s.student_name " +
                "FROM exam_student_allocation ea " +
                "JOIN student s ON ea.student_id = s.student_id " +
                "WHERE ea.exam_det_id = ?");
            ps.setInt(1, examId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public int getPassId(int score) {
        int passId = 0;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT pass_id FROM passing_criteria " +
                "WHERE pass_criteria_score <= ? " +
                "ORDER BY pass_criteria_score DESC LIMIT 1");
            ps.setInt(1, score);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                passId = rs.getInt("pass_id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return passId;
    }

    public void saveScore(int examId, int studentId,
                          int score, int passId, String comments) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "INSERT INTO exam_score " +
                "(exam_det_id, student_id, pass_id, exam_score, exam_comments) " +
                "VALUES (?, ?, ?, ?, ?)");
            ps.setInt(1, examId);
            ps.setInt(2, studentId);
            ps.setInt(3, passId);
            ps.setInt(4, score);
            ps.setString(5, comments);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

