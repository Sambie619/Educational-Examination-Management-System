<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.BatchDAO"%>
<%@ page import="com.luminar.dao.ReportDAO"%>
<%@ page import="java.sql.ResultSet"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Batch Report</title>
</head>
<body>
	<h3>Batch-wise Performance Report</h3>

	<form method="get">
		Batch: <select name="batchId" onchange="this.form.submit()">
			<option value="">-- Select Batch --</option>
			<%
			BatchDAO bdao = new BatchDAO();
			ResultSet brs = bdao.getAllBatches();
			while (brs.next()) {
			%>
			<option value="<%=brs.getInt("batch_id")%>">
				<%=brs.getString("batch_name")%>
			</option>
			<%
			}
			%>
		</select>
	</form>

	<br>

	<%
	if (request.getParameter("batchId") != null) {
		int batchId = Integer.parseInt(request.getParameter("batchId"));
		ReportDAO rdao = new ReportDAO();
		ResultSet rs = rdao.getBatchReport(batchId);
	%>

	<table border="1">
		<tr>
			<th>Exam</th>
			<th>Student</th>
			<th>Score</th>
			<th>Status</th>
		</tr>

		<%
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getString("exam_det_name")%></td>
			<td><%=rs.getString("student_name")%></td>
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