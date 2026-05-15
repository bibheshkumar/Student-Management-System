<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
       <h2>Update here...</h2>
       
       <form action="updateReg"  method="post">
	      <pre>
	         
             Email:<input type="text" name="email"  value="<%=request.getAttribute("email") %>"/>
              mob:<input type="text" name="mob"  value="<%=request.getAttribute("mob")%>"/>
              <input type="submit" value="update" />
          </pre>
          
	</form>
	
	<%    
	      if(request.getAttribute("msg")!=null){
	      out.println(request.getAttribute("msg"));
	      }
    %>
</body>
</html>