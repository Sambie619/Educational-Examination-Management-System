<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.DepartmentDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h3>Exam Mode</h3>

	<form action="../addExamMode" method="post">

		Department: <select name="deptId" required>
			<%
			DepartmentDAO dao = new DepartmentDAO();
			ResultSet rs = dao.getAllDepartments();
			while (rs.next()) {
			%>
			<option value="<%=rs.getInt("dept_id")%>">
				<%=rs.getString("dept_name")%>
			</option>
			<%
			}
			%>
		</select> <br>
		<br> Exam Mode: <input type="text" name="examMode" required>

		<br>
		<br> <input type="submit" value="Add Exam Mode">

	</form>
</body>
</html>