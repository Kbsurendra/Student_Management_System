<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <h2> Add Student</h2>
  <form action="/student/add" method="post">
  name:<input type="text" name="name"> <br>
  branch: <input type="text" name="branch"> <br>
  <button type="submit">Add</button>
  </form>
  <a href="students/view">View Students</a>
</body>
</html>