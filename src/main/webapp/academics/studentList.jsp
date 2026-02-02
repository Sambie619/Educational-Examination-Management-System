<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.StudentDAO" %>
<%@ page import="java.sql.ResultSet" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student List</title>
</head>
<body>
<h3>Student List</h3>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Batch</th>
    <th>Action</th>
</tr>

<%
    StudentDAO dao = new StudentDAO();
    ResultSet rs = dao.getActiveStudents();

    while (rs.next()) {
%>
<tr>
    <td><%= rs.getInt("student_id") %></td>
    <td><%= rs.getString("student_name") %></td>
    <td><%= rs.getString("batch_name") %></td>
    <td>
        <a href="editStudent.jsp?id=<%= rs.getInt("student_id") %>">Edit</a> |
        <a href="../disableStudent?id=<%= rs.getInt("student_id") %>"
           onclick="return confirm('Disable this student?')">Disable</a>
    </td>
</tr>
<%
    }
%>
</table>

<a href="home.jsp">Back</a>
</body>
</html>