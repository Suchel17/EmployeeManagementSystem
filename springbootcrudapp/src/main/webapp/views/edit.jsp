<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1 style="color: green">Employee update Form</h1>

	<form action="update" >

		<input type="number" placeholder="Enter Your ID" name="id" value="${e.id}"><br><br>
		<input type="text" placeholder="Enter Your name" name="name" value="${e.name}"><br><br>
		<input type="text" placeholder="Enter Your Cityname" name="cityname" value="${e.cityname}"><br><br>
		<input type="text" placeholder="Enter Your username" name="username" value="${e.username}"><br><br>
		<input type="text" placeholder="Enter Your password" name="password" value="${e.password}"><br><br>

		<input type="submit" value="UPDATE">

	</form>
</body>
</html>