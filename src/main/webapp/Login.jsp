<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
	<h1>Login here</h1>
	<form action=login method="post">
	
             Email: <input type="text" name="email" />
             password:<input type="password" name="password" />
              <input type="submit" value="login" />
       
	</form>
	<%    
	      if(request.getAttribute("error")!=null){
	      out.println(request.getAttribute("error"));
	      }
    %>
   
	</body>
</html>