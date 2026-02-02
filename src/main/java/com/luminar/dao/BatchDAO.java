package com.luminar.dao;

import com.luminar.util.DBUtil;
import java.sql.*;

public class BatchDAO {

	public void addBatch(int courseId, String batchName, boolean isCombined) {
		try {
			Connection con = DBUtil.getConnection();
			String sql = "INSERT INTO batch (course_id, batch_name, is_combined) VALUES (?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, courseId);
			ps.setString(2, batchName);
			ps.setBoolean(3, isCombined);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet getAllBatches() {
	    ResultSet rs = null;
	    try {
	        Connection con = DBUtil.getConnection();
	        String sql =
	            "SELECT b.batch_id, b.batch_name, b.is_combined, c.course_name " +
	            "FROM batch b " +
	            "JOIN course c ON b.course_id = c.course_id";
	        rs = con.prepareStatement(sql).executeQuery();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return rs;
	}


	public ResultSet getBatchById(int id) {
		ResultSet rs = null;
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM batch WHERE batch_id = ?");
			ps.setInt(1, id);
			rs = ps.executeQuery();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	public void updateBatch(int batchId, int courseId, String batchName) {
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con
					.prepareStatement("UPDATE batch SET course_id = ?, batch_name = ? WHERE batch_id = ?");
			ps.setInt(1, courseId);
			ps.setString(2, batchName);
			ps.setInt(3, batchId);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet getOriginalBatches() {
		ResultSet rs = null;
		try {
			Connection con = DBUtil.getConnection();
			rs = con.prepareStatement("SELECT * FROM batch WHERE is_combined = false").executeQuery();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	public int insertCombinedBatch(int courseId, String batchName) {
		int generatedId = 0;
		try {
			Connection con = DBUtil.getConnection();
			String sql = "INSERT INTO batch (course_id, batch_name, is_combined) VALUES (?, ?, true)";
			PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, courseId);
			ps.setString(2, batchName);
			ps.executeUpdate();

			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				generatedId = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return generatedId;
	}

	public void insertBatchMapping(int combinedBatchId, int originalBatchId) {
		try {
			Connection con = DBUtil.getConnection();
			PreparedStatement ps = con
					.prepareStatement("INSERT INTO batch_mapping (combined_batch_id, original_batch_id) VALUES (?, ?)");
			ps.setInt(1, combinedBatchId);
			ps.setInt(2, originalBatchId);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
