<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h1>Register Success</h1>
   
   <table border="2">
   
   	<thead>
   		<tr>
   			<th>ID</th>
   			<th>Employee Name</th>
   			<th>CityName</th>
   			<th>Username</th>
   			<th>Password</th>
   			<th>Delete</th>
   			<th>Edit</th>
   		</tr>
   	</thead>	
   	
   	<tbody>
   		
   			<c:forEach items="${data}" var="emp">
   				
   				<tr>
   					<td>${emp.id}</td>
   					<td>${emp.name}</td>
   					<td>${emp.cityname}</td>
   					<td>${emp.username}</td>
   					<td>${emp.password}</td>
   					<td><a href="delete?id=${emp.id}">delete</a></td>
   					<td><a href="edit?id=${emp.id}">edit</a></td>
   				</tr>
   			
   			</c:forEach>
   		
   	</tbody>
   		
   </table>
   
   
</body>
</html>