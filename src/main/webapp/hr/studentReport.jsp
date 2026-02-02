<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.StudentDAO"%>
<%@ page import="com.luminar.dao.ReportDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Report</title>
</head>
<body>
	<h3>Student-wise Progress Report</h3>

	<form method="get">
		Student: <select name="studentId" onchange="this.form.submit()">
			<option value="">-- Select Student --</option>
			<%
			StudentDAO sdao = new StudentDAO();
			ResultSet srs = sdao.getActiveStudents();
			while (srs.next()) {
			%>
			<option value="<%=srs.getInt("student_id")%>">
				<%=srs.getString("student_name")%>
			</option>
			<%
			}
			%>
		</select>
	</form>

	<br>

	<%
	if (request.getParameter("studentId") != null) {
		int studentId = Integer.parseInt(request.getParameter("studentId"));
		ReportDAO rdao = new ReportDAO();
		ResultSet rs = rdao.getStudentReport(studentId);
	%>

	<table border="1">
		<tr>
			<th>Exam</th>
			<th>Score</th>
			<th>Status</th>
		</tr>

		<%
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getString("exam_det_name")%></td>
			<td><%=rs.getInt("exam_score")%></td>
			<td><%=rs.getString("pass_criteria_status")%></td>
		</tr>
		<%
		}
		}
		%>
	</table>

</body>
</html>