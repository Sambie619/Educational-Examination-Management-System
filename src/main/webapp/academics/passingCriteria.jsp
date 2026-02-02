<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>passing criteria</title>
</head>
<body>
	<h3>Passing Criteria</h3>

	<form action="../addPassingCriteria" method="post">

		Minimum Score: <input type="number" name="score" required> <br>
		<br> Status: <input type="text" name="status"
			placeholder="PASS - EXCELLENT / FAIL" required> <br>
		<br> <input type="submit" value="Add Criteria">

	</form>

</body>
</html>