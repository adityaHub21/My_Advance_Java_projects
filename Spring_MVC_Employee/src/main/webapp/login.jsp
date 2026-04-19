<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style >

h1 {
	text-align: center;
	color: brown ;
}

</style>
</head>
<body>
	<h1 align="center">Welcome to login JSP page...</h1>


	<form action="logindetails" method="post">

		Enter your Name : <input type="text" name="empname"> <br> <br>
		 Enter your Password : <input type="password" name="emppassword"> <br> <br>

		<button type="submit">Send Data</button>
	</form>


</body>
</html>