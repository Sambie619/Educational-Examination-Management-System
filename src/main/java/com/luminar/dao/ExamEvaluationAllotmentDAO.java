package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class ExamEvaluationAllotmentDAO {

    public void assignEvaluator(int examId, int trainerId) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "INSERT INTO exam_evaluation_allotment " +
                "(exam_det_id, exam_evaluation_person) VALUES (?, ?)");
            ps.setInt(1, examId);
            ps.setInt(2, trainerId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

