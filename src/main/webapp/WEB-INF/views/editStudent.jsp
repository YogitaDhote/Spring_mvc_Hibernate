<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Update Student </h2>
<form action="update" method="post">

    <input type="hidden" name="id" value="${student.sid}">

    Name:
    <input type="text" name="name" value="${student.name}">
    <br><br>

    Email:
    <input type="email" name="email" value="${student.email}">
    <br><br>

    Course:
    <input type="text" name="course" value="${student.course}">
    <br><br>

    Gender:
    <input type="radio" name="gender" value="Male"
        ${student.gender == 'Male' ? 'checked' : ''}> Male

    <input type="radio" name="gender" value="Female"
        ${student.gender == 'Female' ? 'checked' : ''}> Female

    <br><br>

    <button type="submit">Update Student</button>

</form>
</body>
</html>