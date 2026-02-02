<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.ExamDetailsDAO"%>
<%@ page import="com.luminar.dao.StaffDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>evaluation allotment</title>
</head>
<body>
	<h3>Exam Evaluation Allotment</h3>

	<form action="../assignEvaluator" method="post">

		Exam: <select name="examId" required>
			<%
			ExamDetailsDAO examDao = new ExamDetailsDAO();
			ResultSet exRs = examDao.getAllExams();
			while (exRs.next()) {
			%>
			<option value="<%=exRs.getInt("exam_det_id")%>">
				<%=exRs.getString("exam_det_name")%> (
				<%=exRs.getString("batch_name")%> )
			</option>
			<%
			}
			%>
		</select> <br>
		<br> Evaluator (Trainer): <select name="trainerId" required>
			<%
			StaffDAO staffDao = new StaffDAO();
			ResultSet trRs = staffDao.getTrainers(); // dept = TRAINER
			while (trRs.next()) {
			%>
			<option value="<%=trRs.getInt("staff_id")%>">
				<%=trRs.getString("staff_name")%>
			</option>
			<%
			}
			%>
		</select> <br>
		<br> <input type="submit" value="Assign">

	</form>

</body>
</html>