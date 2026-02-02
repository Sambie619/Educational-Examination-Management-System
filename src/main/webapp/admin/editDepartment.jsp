<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.DepartmentDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Department</title>
</head>
<body>
	<%
	int deptId = Integer.parseInt(request.getParameter("id"));
	DepartmentDAO dao = new DepartmentDAO();
	ResultSet rs = dao.getDepartmentById(deptId);
	rs.next();
	%>

	<h3>Edit Department</h3>

	<form action="../updateDepartment" method="post">
		<input type="hidden" name="deptId" value="<%=deptId%>">

		Department Name: <input type="text" name="deptName"
			value="<%=rs.getString("dept_name")%>" required> <br>
		<br> <input type="submit" value="Update">
	</form>
</body>
</html>