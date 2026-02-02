package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class ReportDAO {

    public ResultSet getExamReport(int examId) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT s.student_name, es.exam_score, pc.pass_criteria_status, es.exam_comments " +
                "FROM exam_score es " +
                "JOIN student s ON es.student_id = s.student_id " +
                "JOIN passing_criteria pc ON es.pass_id = pc.pass_id " +
                "WHERE es.exam_det_id = ?");
            ps.setInt(1, examId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    
    public ResultSet getBatchReport(int batchId) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT ed.exam_det_name, s.student_name, es.exam_score, pc.pass_criteria_status " +
                "FROM exam_score es " +
                "JOIN exam_details ed ON es.exam_det_id = ed.exam_det_id " +
                "JOIN student s ON es.student_id = s.student_id " +
                "JOIN passing_criteria pc ON es.pass_id = pc.pass_id " +
                "WHERE s.batch_id = ?");
            ps.setInt(1, batchId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    
    public ResultSet getStudentReport(int studentId) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT ed.exam_det_name, es.exam_score, pc.pass_criteria_status " +
                "FROM exam_score es " +
                "JOIN exam_details ed ON es.exam_det_id = ed.exam_det_id " +
                "JOIN passing_criteria pc ON es.pass_id = pc.pass_id " +
                "WHERE es.student_id = ?");
            ps.setInt(1, studentId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

}



