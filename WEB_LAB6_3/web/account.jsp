<%-- 
    Document   : account
    Created on : 09-May-2023, 10:48:21
    Author     : mac
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Java.AccountBean" %>
<html>
<head>
    <title>Account Information</title>
</head>
<body>

<h2 style="text-align: center">Please provide your account information</h2>

<form action="ShoppingServlet" method="post">
    <table>
        <tr>
            <td><b>Name:</b></td>
            <td><input type="text" name="name" size="30" placehoder/></td>
        </tr>
        <tr>
            <td><b>VISA Card Number: </b></td>
            <td><input type="text" name="visa" size="30"/></td>
        </tr>
        <tr>
            <td><b>Address: </b></td>
            <td><input type="text" name="address" size="30"/></td>
        </tr>
        <tr>
            <td></td>
            <td><input type="submit" name="submit" value="Submit"/></td>
        </tr>
    </table>
</form>

</body>
</html>

