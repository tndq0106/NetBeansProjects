<%-- 
    Document   : index
    Created on : 15-May-2023, 22:35:42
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
        
        <h1>Load the content of xml file by using servlet</h1>
        <form action="${pageContext.request.contextPath}/DOMBookServlet" method="post">
            <input type="submit" value="Submit">
        </form>
        
        
        
    </body>
</html>