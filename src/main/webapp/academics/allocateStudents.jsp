<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.ExamDetailsDAO"%>
<%@ page import="com.luminar.dao.StudentDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>allocate students</title>
</head>
<body>
	<h3>Allocate Students to Exam</h3>

	<form method="get">
		Exam: <select name="examId" onchange="this.form.submit()">
			<option value="">-- Select Exam --</option>
			<%
			ExamDetailsDAO examDao = new ExamDetailsDAO();
			ResultSet exRs = examDao.getAllExams();
			while (exRs.next()) {
			%>
			<option value="<%=exRs.getInt("exam_det_id")%>"
				<%=request.getParameter("examId") != null
		&& request.getParameter("examId").equals(String.valueOf(exRs.getInt("exam_det_id"))) ? "selected" : ""%>>
				<%=exRs.getString("exam_det_name")%> (
				<%=exRs.getString("batch_name")%> )
			</option>
			<%
			}
			%>
		</select>
	</form>

	<br>

	<%
	String examIdStr = request.getParameter("examId");
	if (examIdStr != null) {
		int examId = Integer.parseInt(examIdStr);
		StudentDAO sdao = new StudentDAO();
		ResultSet srs = sdao.getEligibleStudentsForExam(examId);
	%>

	<form action="../allocateStudents" method="post">
		<input type="hidden" name="examId" value="<%=examId%>">

		<%
		while (srs.next()) {
		%>
		<input type="checkbox" name="studentIds"
			value="<%=srs.getInt("student_id")%>">
		<%=srs.getString("student_name")%>
		(
		<%=srs.getString("batch_name")%>
		) <br>
		<%
		}
		%>

		<br> <input type="submit" value="Allocate">
	</form>

	<%
	}
	%>
</body>
</html>