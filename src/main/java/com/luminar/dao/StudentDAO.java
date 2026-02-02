package com.luminar.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.luminar.util.DBUtil;

public class StudentDAO {

	public int addStudent(String name, String contact, String qualification, int age, int batchId) {
		int studentId = 0;
		try {
			Connection con = DBUtil.getConnection();
			String sql = "INSERT INTO student (student_name, student_contact, student_qualification, student_year, batch_id) "
					+ "VALUES (?, ?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, name);
			ps.setString(2, contact);
			ps.setString(3, qualification);
			ps.setInt(4, age);
			ps.setInt(5, batchId);
			ps.executeUpdate();

			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next())
				studentId = rs.getInt(1);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return studentId;
	}

	public ResultSet getActiveStudents() {
		ResultSet rs = null;
		try {
			Connection con = DBUtil.getConnection();
			String sql = "SELECT s.student_id, s.student_name, b.batch_name "
					+ "FROM student s JOIN batch b ON s.batch_id = b.batch_id " + "WHERE s.is_active = true";
			rs = con.prepareStatement(sql).executeQuery();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	public ResultSet getStudentById(int id) {
		ResultSet rs = null;
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE student_id = ?");
			ps.setInt(1, id);
			rs = ps.executeQuery();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	public void updateStudent(int id, String name, String contact, String qualification, int age, int batchId) {
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement("UPDATE student SET student_name=?, student_contact=?, "
					+ "student_qualification=?, student_year=?, batch_id=? " + "WHERE student_id=?");
			ps.setString(1, name);
			ps.setString(2, contact);
			ps.setString(3, qualification);
			ps.setInt(4, age);
			ps.setInt(5, batchId);
			ps.setInt(6, id);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void disableStudent(int id) {
	    try {
	        Connection con = DBUtil.getConnection();
	        PreparedStatement ps =
	          con.prepareStatement(
	            "UPDATE student SET is_active = false WHERE student_id = ?");
	        ps.setInt(1, id);
	        ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public ResultSet getEligibleStudentsForExam(int examId) {
	    ResultSet rs = null;
	    try {
	        Connection con = DBUtil.getConnection();

	        // 1. Get batch + combined flag
	        PreparedStatement ps1 =
	          con.prepareStatement(
	            "SELECT b.batch_id, b.is_combined " +
	            "FROM exam_details ed JOIN batch b " +
	            "ON ed.batch_id = b.batch_id " +
	            "WHERE ed.exam_det_id = ?");
	        ps1.setInt(1, examId);
	        ResultSet brs = ps1.executeQuery();
	        brs.next();

	        int batchId = brs.getInt("batch_id");
	        boolean isCombined = brs.getBoolean("is_combined");

	        if (!isCombined) {
	            // Normal batch
	            PreparedStatement ps =
	              con.prepareStatement(
	                "SELECT s.student_id, s.student_name, b.batch_name " +
	                "FROM student s JOIN batch b ON s.batch_id=b.batch_id " +
	                "WHERE s.batch_id=? AND s.is_active=true");
	            ps.setInt(1, batchId);
	            rs = ps.executeQuery();
	        } else {
	            // Combined batch
	            PreparedStatement ps =
	              con.prepareStatement(
	                "SELECT s.student_id, s.student_name, b.batch_name " +
	                "FROM student s JOIN batch b ON s.batch_id=b.batch_id " +
	                "WHERE s.batch_id IN (" +
	                " SELECT original_batch_id FROM batch_mapping " +
	                " WHERE combined_batch_id=? ) AND s.is_active=true");
	            ps.setInt(1, batchId);
	            rs = ps.executeQuery();
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return rs;
	}



}
