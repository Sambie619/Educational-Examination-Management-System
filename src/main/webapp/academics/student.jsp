<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.BatchDAO" %>
<%@ page import="java.sql.ResultSet" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Add Student</title>
</head>
<body>

<h3>Add Student</h3>

<form action="../addStudent" method="post">

    Name:
    <input type="text" name="name" required><br><br>

    Contact:
    <input type="text" name="contact"><br><br>

    Qualification:
    <input type="text" name="qualification"><br><br>

    Age:
    <input type="number" name="age"><br><br>

    Batch:
    <select name="batchId">
        <%
            BatchDAO dao = new BatchDAO();
            ResultSet rs = dao.getOriginalBatches();
            while (rs.next()) {
        %>
            <option value="<%= rs.getInt("batch_id") %>">
                <%= rs.getString("batch_name") %>
            </option>
        <%
            }
        %>
    </select>

    <br><br>
    <input type="submit" value="Save Student">
</form>



</body>
</html>
