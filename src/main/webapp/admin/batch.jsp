<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.BatchDAO"%>
<%@ page import="com.luminar.dao.CourseDAO"%>
<%@ page import="java.sql.ResultSet"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Batch</title>
</head>
<body>
    <h3>Batch Management</h3>

    <form action="../addBatch" method="post">

        Course: <select name="courseId" required>
            <%
            CourseDAO courseDAO = new CourseDAO();
            ResultSet courseRs = courseDAO.getAllCourses();

            while (courseRs.next()) {
            %>
            <option value="<%=courseRs.getInt("course_id")%>">
                <%=courseRs.getString("course_name")%>
            </option>
            <%
            }
            %>
        </select> <br> <br> 
        Batch Name: <input type="text" name="batchName" required> <br> <br> 
        Combined Batch: <select name="isCombined">
            <option value="false">No</option>
            <option value="true">Yes</option>
        </select> <br> <br> 
        <input type="submit" value="Add Batch">
    </form>

    <table border="1">
        <tr>
            <th>ID</th>
            <th>Batch</th>
            <th>Course</th>
            <th>Action</th>
        </tr>

        <%
        BatchDAO dao = new BatchDAO();
        ResultSet batchRs = dao.getAllBatches();

        while (batchRs.next()) {
        %>
        <tr>
            <td><%=batchRs.getInt("batch_id")%></td>
            <td><%=batchRs.getString("batch_name")%></td>
            <td><%=batchRs.getString("course_name")%></td>
            <td>
            <a href="editBatch.jsp?id=<%= batchRs.getInt("batch_id") %>">Edit</a> |
            <a href="../deleteBatch?id=<%=batchRs.getInt("batch_id")%>">Delete</a>
            </td>
        </tr>
        <%
        }
        %>
    </table>

    <a href="settings.jsp">Back</a>

</body>
</html>