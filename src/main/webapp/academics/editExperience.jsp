<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.StudentExperienceDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Experience</title>
</head>
<body>
	<%
	int expId = Integer.parseInt(request.getParameter("id"));
	int studentId = Integer.parseInt(request.getParameter("studentId"));

	StudentExperienceDAO dao = new StudentExperienceDAO();
	ResultSet rs = dao.getExperienceByStudentId(expId);
	rs.next();
	%>

	<h3>Edit Experience</h3>

	<form action="../updateExperience" method="post">
		<input type="hidden" name="expId" value="<%=expId%>"> <input
			type="hidden" name="studentId" value="<%=studentId%>">

		Company: <input type="text" name="company"
			value="<%=rs.getString("stu_company")%>"><br>
		<br> Designation: <input type="text" name="designation"
			value="<%=rs.getString("stu_designation")%>"><br>
		<br> Experience: <input type="number" name="exp"
			value="<%=rs.getInt("stu_total_exp")%>"><br>
		<br> Technology: <input type="text" name="tech"
			value="<%=rs.getString("stu_technology")%>"><br>
		<br> <input type="submit" value="Update">
	</form>
</body>
</html>