<%-- 
    Document   : new
    Created on : 09-Mar-2023, 01:36:44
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
        <h1>Please insert a new course into the database</h1>
        <form action="../add1" method="post">
            <table>
                <tr>
                    <td>Course ID</td>
                    <td>
                        <input type="text" name="id">
                    </td>
                </tr>
                <tr>
                    <td>Course Name</td>
                    <td>
                        <input type="text" name="name">
                    </td>
                </tr>
                <tr>
                    <td></td>
                    <td><button type="submit">Add</button></td>
                    <td><button href="Course/list.jsp">Cancel</button></td>
                </tr>
            </table>
        </form>
    </body>
</html>
