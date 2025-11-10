<%-- 
    Document   : new
    Created on : 09-Mar-2023, 01:37:24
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
        <h1>Please insert a new student into the database</h1>
        <form action="../add" method="post">
            <table>
                <tr>
                    <td>Student ID</td>
                    <td>
                        <input type="text" name="id">
                    </td>
                </tr>
                <tr>
                    <td>Student Name</td>
                    <td>
                        <input type="text" name="name">
                    </td>
                </tr>
                <tr>
                    <td></td>
                    <td><button type="submit">Add</button></td>
                    <td><button href="Student/list.jsp">Cancel</button></td>
                </tr>
            </table>
        </form>
    </body>
</html>
