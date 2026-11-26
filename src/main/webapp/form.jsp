<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

		<h1>Calculator</h1>

		<form method="get">
			<input type="text" name="num1">
			<input type="text" name="num2">  <br>
		
		<label for="calc">Choose a Operation:</label>	
		<select name="cal" id="calc">
		  <option value="1">+</option>
		  <option value="2">-</option>
		  <option value="3">*</option>
		  <option value="4">/</option>
		</select>
			
			<input type="submit" value="Result">
		</form>
		
		<%
			String num1 = request.getParameter("num1");
			String num2 = request.getParameter("num2");
			String op = request.getParameter("cal");
			
			if(num1 != null && num2 != null && op !=null) {
				int a = Integer.parseInt(num1);
				int b = Integer.parseInt(num2);
				int  operator= Integer.parseInt(op);
				
				int result=0;
				
					switch(operator) {
					
						case 1 : result = a+b;
						break;
						case 2 : result = a-b;
						break;
						case 3 : result = a*b;
						break;
						case 4 : result = a/b;
						break;
					
						default :
							out.println(" Please Enter Valid Number ");
						
					}
					
			
		%>
		
		<h2> Output :  </h2>
		
		<%=  result %>
		
		<% } %>
		
		
</body>
</html>