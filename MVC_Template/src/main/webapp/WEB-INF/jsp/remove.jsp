<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>remove Form</h1>
	<p style="color:green">${sucessMsg }</p>
	<p style="color:red">${errMsg}</p>
	
	<form action="removeUser" method="post">
	
		<input type="text" name="id" placeholder="Enter Id Here"><br><br>
		 <input type="submit" value="remove employee"><br>
		
	</form>
	
</body>
</html>