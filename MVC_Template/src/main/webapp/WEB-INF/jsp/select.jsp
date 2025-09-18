<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1>select Employee form</h1>

<form action="getUser" method="post">
	
		<input type="text" name="id" placeholder="Enter Id Here"><br><br>
		 <input type="submit" value="get employee"><br>
		
	</form>
	
	
	<form action="searchUser" method="get">
    <input type="text" name="name" placeholder="Enter employee name">
    <button type="submit">Search</button>
</form>

<c:if test="${not empty error}">
   <p style="color:red">${error}</p>
</c:if>
	

</body>
</html>