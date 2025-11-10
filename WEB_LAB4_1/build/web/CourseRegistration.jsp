<%-- 
    Document   : newjsp
    Created on : 08-Mar-2023, 00:00:24
    Author     : mac
--%>

<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="com.mysql.cj.xdevapi.Statement"%>
<%@page import="java.sql.Connection"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Course Registration Demo</h1>
        <hr>
        <form method="post" name="myform">
            <div>
                <label>Student ID </label>
                 <input type="text" name="txt_studentID" />
                 <input class="button" type="submit" name="btn_login" value= Login>
            </div>
            
        </form>
        <h3>Manager</h3>
        <a href="">Student Manager</a><br>
        <a href="">Course Manager</a>
       <%@ page import="java.sql.*" %>
<%
try
    {
     Class.forName("com.mysql.cj.jdbc.Driver"); 
     Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
        if(request.getParameter("btn_login")!=null) 
    {
        String dbStudentID;
        String dbStudentName;

        String StudentID;

        StudentID=request.getParameter("txt_studentID");
        

        session.setAttribute("StudentID", StudentID);
        

        PreparedStatement pstmt=null; 

        pstmt=con.prepareStatement("select StudentID,StudentName from student where StudentID=?"); 
        pstmt.setString(1,StudentID);
        
        

        ResultSet rs=pstmt.executeQuery();

 if(rs.next())
 {
	 dbStudentID=rs.getString("studentID");
         dbStudentName=rs.getString("StudentName");
	 

	 if(StudentID.equals(dbStudentID) )
	 {
            session.setAttribute("login",dbStudentID); 
            session.setAttribute("name",dbStudentName);
            response.sendRedirect("course/StudentDetail.jsp"); 
	 }
	 }
	 else
	 {
            request.setAttribute("errorMsg","invalid email or password"); 
	 }

             con.close(); 
	}
	}
            catch(Exception e)
	{
             out.println(e);
	}
	%>
   
    </body>
</html>
