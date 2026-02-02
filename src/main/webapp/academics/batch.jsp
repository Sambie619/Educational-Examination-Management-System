<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.CourseDAO"%>
<%@ page import="com.luminar.dao.BatchDAO"%>
<%@ page import="java.sql.ResultSet"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Create Combined Batch</title>
</head>
<body>

<h3>Create Combined Batch</h3>

<form action="../createCombinedBatch" method="post">

    Course:
    <select name="courseId" required>
        <%
            CourseDAO courseDAO = new CourseDAO();
            ResultSet crs = courseDAO.getAllCourses();
            while (crs.next()) {
        %>
            <option value="<%=crs.getInt("course_id")%>">
                <%=crs.getString("course_name")%>
            </option>
        <%
            }
        %>
    </select>
    <br><br>

    Combined Batch Name:
    <input type="text" name="batchName" required>
    <br><br>

    Select Batches to Combine:<br>
    <%
        BatchDAO batchDAO = new BatchDAO();
        ResultSet brs = batchDAO.getOriginalBatches(); // is_combined = false
        while (brs.next()) {
    %>
        <input type="checkbox" name="batchIds"
               value="<%=brs.getInt("batch_id")%>">
        <%=brs.getString("batch_name")%><br>
    <%
        }
    %>

    <br>
    <input type="submit" value="Create Combined Batch">

</form>

</body>
</html>
