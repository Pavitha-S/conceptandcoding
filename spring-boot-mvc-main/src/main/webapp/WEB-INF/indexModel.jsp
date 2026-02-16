<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>  Alien Model Form </title>
	<head>
    <body>
		Welcome to telusko
		
		<form action="addAlien" method="post">
			
			<h3> Form with the the request params in the parameters</h3>
			
			Enter your id: <input type="text" name="aid"> <br>
			Enter your name : <input type="text" name="aname"><br>
			<input type="submit">
		
		</form>
		
		<br>
		<br>
		<form action="addAlienModel" method="post">
					
					<h3> Form with ModelAtrribute</h3>
					Enter your id: <input type="text" name="aid"> <br>
					Enter your name : <input type="text" name="aname"><br>
					<input type="submit">
				
				</form>
				
				<br>
				<form action="getAlien" method="get">
					
					<h3> Getting only one row based on the aid</h3>
					Enter the id you want: <input type="text" name="aid"><br>
					
					<input type="submit">
				
				<br>
				Model Attribute is woring here: ${name}
	</body>
</html>
