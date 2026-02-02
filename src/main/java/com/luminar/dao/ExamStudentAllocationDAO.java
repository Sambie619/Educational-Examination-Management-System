package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class ExamStudentAllocationDAO {

    public void allocateStudent(int examId, int studentId) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "INSERT INTO exam_student_allocation (exam_det_id, student_id) " +
                "VALUES (?, ?)");
            ps.setInt(1, examId);
            ps.setInt(2, studentId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

