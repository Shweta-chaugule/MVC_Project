<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>login Form</h1>
	<p style="color:green">${sucessMsg }</p>
	<p style="color:red">${errMsg}</p>
	
	<form action="login" method="post">
		<input type="text" name="UserName" placeholder="Enter UserName Here"><br>
		<br> <input type="text" name="pwd" placeholder="Enter password Here"><br>
		<br> <input type="submit" value="login here"><br>
		<br>
	</form>

</body>
</html>