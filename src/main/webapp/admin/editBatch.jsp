<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.BatchDAO"%>
<%@ page import="com.luminar.dao.CourseDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Batches</title>
</head>
<body>
	<%
	int batchId = Integer.parseInt(request.getParameter("id"));
	BatchDAO batchDAO = new BatchDAO();
	ResultSet batchRs = batchDAO.getBatchById(batchId);
	batchRs.next();

	CourseDAO courseDAO = new CourseDAO();
	ResultSet courseRs = courseDAO.getAllCourses();
	%>

	<h3>Edit Batch</h3>

	<form action="../updateBatch" method="post">
		<input type="hidden" name="batchId" value="<%=batchId%>">

		Course: <select name="courseId">
			<%
			while (courseRs.next()) {
				int cid = courseRs.getInt("course_id");
			%>
			<option value="<%=cid%>"
				<%=cid == batchRs.getInt("course_id") ? "selected" : ""%>>
				<%=courseRs.getString("course_name")%>
			</option>
			<%
			}
			%>
		</select> <br>
		<br> Batch Name: <input type="text" name="batchName"
			value="<%=batchRs.getString("batch_name")%>" required> <br>
		<br> <input type="submit" value="Update">
	</form>
</body>
</html>