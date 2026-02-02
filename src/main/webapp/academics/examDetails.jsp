<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.ExamModeDAO"%>
<%@ page import="com.luminar.dao.BatchDAO"%>
<%@ page import="java.sql.ResultSet"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>exam detais</title>
</head>
<body>
	<h3>Create Exam</h3>

	<form action="../addExamDetails" method="post">

		Exam Mode: <select name="examModeId" required>
			<%
			ExamModeDAO emDao = new ExamModeDAO();
			ResultSet emRs = emDao.getAllExamModes();
			while (emRs.next()) {
			%>
			<option value="<%=emRs.getInt("exam_mode_id")%>">
				<%=emRs.getString("exam_mode_name")%> (
				<%=emRs.getString("dept_name")%> )
			</option>
			<%
			}
			%>
		</select> <br>
		<br> Exam Name: <input type="text" name="examName" required>

		<br>
		<br> Exam Date: <input type="date" name="examDate" required>

		<br>
		<br> Batch: <select name="batchId" required>
			<%
			BatchDAO bDao = new BatchDAO();
			ResultSet bRs = bDao.getAllBatches(); // includes combined + normal
			while (bRs.next()) {
			%>
			<option value="<%=bRs.getInt("batch_id")%>">
				<%=bRs.getString("batch_name")%>
				<%=bRs.getBoolean("is_combined") ? "(Combined)" : ""%>
			</option>
			<%
			}
			%>
		</select> <br>
		<br> <input type="submit" value="Add Exam">

	</form>
</body>
</html>