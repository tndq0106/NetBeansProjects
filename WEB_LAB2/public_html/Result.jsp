<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h3>Thank you!</h3>
</br>
<p>Wait for approving by advistor</p>

<p>Information you have sent us:</p>
<p><b>First Name:</b><%= request.getParameter("name")%></p>
<p><b>ID:</b><%= request.getParameter("id")%></p>
<p><b>Email:</b><%= request.getParameter("email")%></p>
<p><b>Gender:</b><%= request.getParameter("gender")%></p>
<%
	String value=request.getParameter("study");
 	out.print("<b>"+"Study at "+"</b>"+value);
%>
<p><b>Subject:</b></p>
<ul>
<li><p><b>Principle of EE1:</b>
   <%= request.getParameter("sub1")%>
</p></li>
<li><p><b>Computer Network:</b>
   <%= request.getParameter("sub2")%>
</p></li>
<li><p><b>Web Applocation Development:</b>
   <%= request.getParameter("sub3")%>
</p></li>
<li><p><b>Object Oriented Programing:</b>
   <%= request.getParameter("sub4")%>
</p></li>
<li><p><b>Computer Graphics:</b>
   <%= request.getParameter("sub5")%>
</p></li>
</ul>

<p><b>Comment:</b><%= request.getParameter("w3review")%></p>
   

</body>
</html>