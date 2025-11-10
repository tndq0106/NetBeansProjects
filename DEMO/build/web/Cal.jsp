<%-- 
    Document   : Cal
    Created on : 03-Mar-2023, 03:34:48
    Author     : mac
--%>

<%@page language="java" contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.lang.*" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Calculation Page</title>
    </head>
    <body bgcolor="pink">
    <center>
        <h1>Calculation!</h1>
        <hr> 
        <form action="Cal.jsp" method="post">
            <label for="num1"><b>Number 1</b></label>
            <input type="text" name ="num1"><br><br>
            <label for = "num2"><b>Number 2</b></label>
            <input type="text" name="num2"><br><br>
            <input type ="radio" name = "r1" value="Add">+ 
            <input type = "radio" name = "r1" value="Sub">- 
            <input type="radio" name="r1" value ="mul">*
            <input type = "radio" name="r1" value="div">/<br><br>
            <input type="submit" name="Submit" value="Compute"> <br><br>
            </center>
        </form>
    <%
        if (request.getParameter("Submit") != null) {
            int num1 = Integer.parseInt(request.getParameter("num1"));
            int num2 = Integer.parseInt(request.getParameter("num2"));
            String operation = request.getParameter("r1");
            if (operation.equals("Add")) {
                int add = num1 + num2;
                out.println("<center>" + "Addition is: " + add + "</center>");
            } else if (operation.equals("Sub")) {
                int sub = num1 - num2;
                out.println("<center>" + "Substraction is: " + sub + "</center>");
            } else if (operation.equals("mul")) {
                int mul = num1 * num2;
                out.println("<center>" + "Multiplication is: " + mul + "</center>");
            } else if (operation.equals("div")) {
                int div = num1 / num2;
                if (num1 >= num2) {
                    out.println("<center>" + "Division is: " + div + "</center>");
                } else {
                    out.println("<center> The division cannot be performed </center>");
                }
            }
        }
    %>
    </center>
</body>
</html>
