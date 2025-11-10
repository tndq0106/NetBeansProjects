<%-- 
    Document   : CourseDetail
    Created on : 09-Mar-2023, 00:55:57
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
        <h1>Course Details</h1>
        <p name="ID">Course ID: <%= session.getAttribute("login")%></p><br>
        <p>Course name: <%= session.getAttribute("name")%></p><br>
        <h3>Student list</h3>
    </body>
</html>
