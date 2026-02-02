package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class TrainerDAO {

    public ResultSet getAssignedExams(int trainerId) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
              con.prepareStatement(
                "SELECT ed.exam_det_id, ed.exam_det_name, b.batch_name " +
                "FROM exam_evaluation_allotment ea " +
                "JOIN exam_details ed ON ea.exam_det_id = ed.exam_det_id " +
                "JOIN batch b ON ed.batch_id = b.batch_id " +
                "WHERE ea.exam_evaluation_person = ?");
            ps.setInt(1, trainerId);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
}
