
<%-- 
    Document   : index
    Created on : 09-Mar-2023, 01:36:33
    Author     : mac
--%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="com.mysql.cj.xdevapi.Statement"%>
<%@page import="java.sql.Connection"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Course List</title>
    </head>
    <body>
        <h1>Course List</h1>
        <table>
            <tr>
                <th>Course ID</th>
                <th>Course Name</th>
                <th>Action</th>
            </tr>
            <c:forEach items="${listS}" var="x">
            <tr>
                <td><a value="${x.id}">${x.id}</a></td>
                <td><a value="${x.name}" name="courselink" href="Course/view.jsp?sname=${x.name}&sid=${x.id}">${x.name}</a></td>
                <td><a href="Course/update.jsp?sid=${x.id}">Edit</a>
                    <a href="delete1?sid=${x.id}">Delete</a>
                </td>
            </tr>
            </c:forEach>
        </table>
        <a href="Course/add.jsp">New course</a><hr>
        <a href="index.jsp">homepage</a>
        
      
    </body>
</html>
