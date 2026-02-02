<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.CourseDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>course</title>
</head>
<body>
	<h3>Course Management</h3>

	<form action="../addCourse" method="post">
		Course Name: <input type="text" name="courseName" required> <input
			type="submit" value="Add">
	</form>

	<br>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Course</th>
			<th>Action</th>
		</tr>

		<%
		CourseDAO dao = new CourseDAO();
		ResultSet rs = dao.getAllCourses();

		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getInt("course_id")%></td>
			<td><%=rs.getString("course_name")%></td>
			<td>
			<a href="editCourse.jsp?id=<%= rs.getInt("course_id") %>">Edit</a> |
			<a href="../deleteCourse?id=<%=rs.getInt("course_id")%>">Delete</a>
			</td>
		</tr>
		<%
		}
		%>
	</table>

	<a href="settings.jsp">Back</a>

</body>
</html>