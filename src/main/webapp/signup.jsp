<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Sign up</title>
</head>
<body>
<form action="signup" method="post">

    Department:
    <select name="deptId" required>
        <option value="2">Academics</option>
        <option value="3">Trainer</option>
        <option value="4">HR</option>
    </select>
    <br><br>

    Staff Roll No:
    <input type="text" name="rollNo" required>
    <br><br>

    Login Name:
    <input type="text" name="username" required>
    <br><br>

    Password:
    <input type="password" name="password" required>
    <br><br>

    <input type="submit" value="Sign Up">
</form>

</body>
</html>