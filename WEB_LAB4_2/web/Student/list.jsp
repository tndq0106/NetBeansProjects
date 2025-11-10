<%-- 
    Document   : index
    Created on : 09-Mar-2023, 01:37:15
    Author     : mac
--%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Student list</title>
    </head>
    <body>
        <h1>Student List</h1>
        <table>
            <tr>
                <th>Student ID</th>
                <th>Student Name</th>
                <th>Action</th>
            </tr>
            <c:forEach items="${listS}" var="x">
            <tr>
                <td>${x.id}</td>
                <td>${x.name}</td>
                <td><a href="Student/update.jsp?sid=${x.id}">Edit</a>
                    <a href="delete?sid=${x.id}">Delete</a>
                </td>
            </tr>
            </c:forEach>
        </table>
        <a href="Student/add.jsp">New student</a><hr>
        <a href="index.jsp">homepage</a>
    </body>
</html>
