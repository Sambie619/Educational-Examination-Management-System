<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.DepartmentDAO"%>
<%@ page import="java.sql.ResultSet"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Department</title>
</head>
<body>
	<h3>Department Management</h3>

	<form action="../addDepartment" method="post">
		Department Name: <input type="text" name="deptName" required>
		<input type="submit" value="Add">
	</form>

	<br>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Department</th>
			<th>Action</th>
		</tr>

		<%
		DepartmentDAO dao = new DepartmentDAO();
		ResultSet rs = dao.getAllDepartments();

		while (rs.next()) {
		%>
		<tr>
			<td><%=rs.getInt("dept_id")%></td>
			<td><%=rs.getString("dept_name")%></td>
			<td>
			<a href="editDepartment.jsp?id=<%= rs.getInt("dept_id") %>">Edit</a>|
			<a href="../deleteDepartment?id=<%=rs.getInt("dept_id")%>">Delete</a>
			</td>
		</tr>
		<%
		}
		%>
	</table>


	<a href="settings.jsp">Back</a>

</body>
</html>