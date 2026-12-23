<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<jsp:useBean id="Student"
             class="weekend.StudentBean"
             scope="request" />

<jsp:setProperty name="Student" property="name" />
<jsp:setProperty name="Student" property="age" />
<jsp:setProperty name="Student" property="department" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>

<body>

<h2>Student Details</h2>

Name:
<jsp:getProperty property="name" name="Student" />
<br><br>

Age:
<jsp:getProperty property="age" name="Student" />
<br><br>

Department:
<jsp:getProperty property="department" name="Student" />
<br><br>

</body>
</html>