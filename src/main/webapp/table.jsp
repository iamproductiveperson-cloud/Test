<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
			<%= 
			
			"Anything" 
			
			%>
			
		<%
	    
		String name = "Geek";
	
		out.println("Hello, " + name);
	%>


<%! 
 	int a=100;

%>

<%
out.println(" value of a = " +a);
%>

<%=
	a
%>


<!-- 	<form action="view">
		<input type="text" name="n1">
	</form> -->

			
</body>
</html>