<%-- 
    Document   : Account
    Created on : 25-Apr-2023, 11:57:41
    Author     : mac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        
        <h1 style="text-align: center">Please provide your account information</h1>
        <form method="post" action="./ShoppingServlet">
            <label for="name">Name:</label>
		<input type="text" id="name" name="name" required><br><br>
		
            <label for="visa">VISA Card Number:</label>
		<input type="number" id="visa" name="visa" required><br><br>
		
            <label for="address">Address:</label>
		<input type="text" id="address" name="address" required><br><br>
		
            <input type="submit" name="submit" value="Submit">
	
        </form>
    </body>
</html>
