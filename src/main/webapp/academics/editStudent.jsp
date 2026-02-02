<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ page import="com.luminar.dao.StudentExperienceDAO"%>
<%@ page import="com.luminar.dao.StudentDAO"%>
<%@ page import="com.luminar.dao.BatchDAO"%>
<%@ page import="java.sql.ResultSet"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Student</title>
</head>
<body>
	<%
	int studentId = Integer.parseInt(request.getParameter("id"));
	StudentDAO sdao = new StudentDAO();
	ResultSet rs = sdao.getStudentById(studentId);
	rs.next();

	BatchDAO bdao = new BatchDAO();
	ResultSet brs = bdao.getOriginalBatches();
	%>

	<h3>Edit Student</h3>

	<form action="../updateStudent" method="post">
		<input type="hidden" name="studentId" value="<%=studentId%>">

		Name: <input type="text" name="name"
			value="<%=rs.getString("student_name")%>"><br> <br>
		Contact: <input type="text" name="contact"
			value="<%=rs.getString("student_contact")%>"><br> <br>
		Qualification: <input type="text" name="qualification"
			value="<%=rs.getString("student_qualification")%>"><br>
		<br> Age: <input type="number" name="age"
			value="<%=rs.getInt("student_year")%>"><br> <br>
		Batch: <select name="batchId">
			<%
			while (brs.next()) {
				int bid = brs.getInt("batch_id");
			%>
			<option value="<%=bid%>"
				<%=bid == rs.getInt("batch_id") ? "selected" : ""%>>
				<%=brs.getString("batch_name")%>
			</option>
			<%
			}
			%>
		</select> <br> <br> <input type="submit" value="Update Student">
	</form>

	<hr>
	<h3>Student Experience</h3>

	<table border="1">
		<tr>
			<th>Company</th>
			<th>Designation</th>
			<th>Experience</th>
			<th>Technology</th>
			<th>Action</th>
		</tr>

		<%
		StudentExperienceDAO edao = new StudentExperienceDAO();
		ResultSet ers = edao.getExperienceByStudentId(studentId);

		while (ers.next()) {
		%>
		<tr>
			<td><%=ers.getString("stu_company")%></td>
			<td><%=ers.getString("stu_designation")%></td>
			<td><%=ers.getInt("stu_total_exp")%></td>
			<td><%=ers.getString("stu_technology")%></td>
			<td><a
				href="editExperience.jsp?id=<%=ers.getInt("stu_exp_id")%>&studentId=<%=studentId%>">Edit</a>
				| <a
				href="../deleteExperience?id=<%=ers.getInt("stu_exp_id")%>&studentId=<%=studentId%>"
				onclick="return confirm('Delete this experience?')">Delete</a></td>
		</tr>
		<%
		}
		%>
	</table>

	<br>

	<h4>Add Experience</h4>
	<form action="../addExperience" method="post">
		<input type="hidden" name="studentId" value="<%=studentId%>">

		Company: <input type="text" name="company"><br>
		<br> Designation: <input type="text" name="designation"><br>
		<br> Experience (Years): <input type="number" name="exp"><br>
		<br> Technology: <input type="text" name="tech"><br>
		<br> <input type="submit" value="Add Experience">
	</form>

</body>
</html>