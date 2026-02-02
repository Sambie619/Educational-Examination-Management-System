<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.CourseDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Course</title>
</head>
<body>
	<%
	int courseId = Integer.parseInt(request.getParameter("id"));
	CourseDAO dao = new CourseDAO();
	ResultSet rs = dao.getCourseById(courseId);
	rs.next();
	%>

	<h3>Edit Course</h3>

	<form action="../updateCourse" method="post">
		<input type="hidden" name="courseId" value="<%=courseId%>">

		Course Name: <input type="text" name="courseName"
			value="<%=rs.getString("course_name")%>" required> <br>
		<br> <input type="submit" value="Update">
	</form>
</body>
</html>