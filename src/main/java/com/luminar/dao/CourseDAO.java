package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class CourseDAO {

    public void addCourse(String name) {
        try {
            Connection con = DBUtil.getConnection();
            String sql = "INSERT INTO course (course_name) VALUES (?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllCourses() {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            rs = con.prepareStatement("SELECT * FROM course").executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
    
    public ResultSet getCourseById(int id) {
        ResultSet rs = null;
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM course WHERE course_id = ?");
            ps.setInt(1, id);
            rs = ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }

    public void updateCourse(int id, String name) {
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
                con.prepareStatement(
                  "UPDATE course SET course_name = ? WHERE course_id = ?");
            ps.setString(1, name);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
