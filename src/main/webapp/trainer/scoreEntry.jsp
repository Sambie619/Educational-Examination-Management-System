<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.ScoreEntryDAO" %>
<%@ page import="java.sql.ResultSet" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Score Entry</title>
</head>
<body>
<%
int examId = Integer.parseInt(request.getParameter("examId"));
ScoreEntryDAO dao = new ScoreEntryDAO();
ResultSet rs = dao.getStudentsForScoring(examId);
%>

<h3>Score Entry</h3>

<form action="../submitScore" method="post">
<input type="hidden" name="examId" value="<%= examId %>">

<table border="1">
<tr>
    <th>Student</th>
    <th>Score</th>
    <th>Comments</th>
</tr>

<%
while (rs.next()) {
%>
<tr>
    <td>
        <%= rs.getString("student_name") %>
        <input type="hidden" name="studentId"
               value="<%= rs.getInt("student_id") %>">
    </td>
    <td>
        <input type="number" name="score_<%= rs.getInt("student_id") %>"
               required>
    </td>
    <td>
        <input type="text" name="comment_<%= rs.getInt("student_id") %>">
    </td>
</tr>
<%
}
%>
</table>

<br>
<input type="submit" value="Submit Scores">
</form>

</body>
</html>