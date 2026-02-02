<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.TrainerDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Assigned Exams</title>
</head>
<body>
	<%
	Integer trainerIdObj = (Integer) session.getAttribute("staffId");
	if (trainerIdObj == null) {
	    response.sendRedirect("../login.jsp");
	    return;
	}
	int trainerId = trainerIdObj;

	TrainerDAO dao = new TrainerDAO();
	ResultSet rs = dao.getAssignedExams(trainerId);
	%>

	<h3>Assigned Exams</h3>

	<table border="1">
		<tr>
			<th>Exam Name</th>
			<th>Batch</th>
			<th>Action</th>
		</tr>

		<%
		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getString("exam_det_name")%></td>
			<td><%=rs.getString("batch_name")%></td>
			<td><a
				href="scoreEntry.jsp?examId=<%=rs.getInt("exam_det_id")%>">
					Enter Scores </a></td>
		</tr>
		<%
		}
		%>
	</table>

</body>
</html>