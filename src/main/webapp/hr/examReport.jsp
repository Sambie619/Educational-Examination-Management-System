<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.ExamDetailsDAO"%>
<%@ page import="com.luminar.dao.ReportDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Exam Report</title>
</head>
<body>
	<h3>Exam-wise Result Report</h3>

	<form method="get">
		Exam: <select name="examId" onchange="this.form.submit()">
			<option value="">-- Select Exam --</option>
			<%
			ExamDetailsDAO dao = new ExamDetailsDAO();
			ResultSet ers = dao.getAllExams();
			while (ers.next()) {
			%>
			<option value="<%=ers.getInt("exam_det_id")%>"
				<%=request.getParameter("examId") != null
		&& request.getParameter("examId").equals(String.valueOf(ers.getInt("exam_det_id"))) ? "selected" : ""%>>
				<%=ers.getString("exam_det_name")%>
			</option>
			<%
			}
			%>
		</select>
	</form>

	<br>

	<%
	if (request.getParameter("examId") != null) {
		int examId = Integer.parseInt(request.getParameter("examId"));
		ReportDAO rdao = new ReportDAO();
		ResultSet rs = rdao.getExamReport(examId);
	%>

	<table border="1">
		<tr>
			<th>Student</th>
			<th>Score</th>
			<th>Status</th>
			<th>Comments</th>
		</tr>

		<%
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getString("student_name")%></td>
			<td><%=rs.getInt("exam_score")%></td>
			<td><%=rs.getString("pass_criteria_status")%></td>
			<td><%=rs.getString("exam_comments")%></td>
		</tr>
		<%
		}
		}
		%>
	</table>

</body>
</html>