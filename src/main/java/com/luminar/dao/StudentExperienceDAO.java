package com.luminar.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.luminar.util.DBUtil;

public class StudentExperienceDAO {

	public void addExperience(int studentId, String company, String designation, int exp, String tech) {
		try {
			Connection con = DBUtil.getConnection();
			String sql = "INSERT INTO student_experience (student_id, stu_company, stu_designation, stu_total_exp, stu_technology) "
					+ "VALUES (?, ?, ?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, studentId);
			ps.setString(2, company);
			ps.setString(3, designation);
			ps.setInt(4, exp);
			ps.setString(5, tech);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet getExperienceByStudentId(int studentId) {
		ResultSet rs = null;
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM student_experience WHERE student_id = ?");
			ps.setInt(1, studentId);
			rs = ps.executeQuery();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	public void updateExperience(int expId, String company, String designation, int exp, String tech) {
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con
					.prepareStatement("UPDATE student_experience SET stu_company=?, stu_designation=?, "
							+ "stu_total_exp=?, stu_technology=? WHERE stu_exp_id=?");
			ps.setString(1, company);
			ps.setString(2, designation);
			ps.setInt(3, exp);
			ps.setString(4, tech);
			ps.setInt(5, expId);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void deleteExperience(int expId) {
	    try {
	        Connection con = DBUtil.getConnection();
	        PreparedStatement ps =
	          con.prepareStatement(
	            "DELETE FROM student_experience WHERE stu_exp_id = ?");
	        ps.setInt(1, expId);
	        ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


}
