<%-- 
    Document   : BeanCounter
    Created on : 25-Apr-2023, 09:14:36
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
        <h2>Testing JSP and Java Bean</h2><hr>
            <jsp:useBean id="counter"
                        scope="session" 
                        class="Java.Counter"/>
            <jsp:setProperty name="counter" 
                            property="count" 
                            param="count"/>
        <%
            out.println("Value of counter:"+counter.getCount()+"<BR>");
        %>


    </body>
</html>
