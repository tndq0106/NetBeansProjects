<%-- 
    Document   : view
    Created on : 09-Mar-2023, 01:37:04
    Author     : mac
--%>

<%@page import="java.io.PrintWriter"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Course's Details</h1>
        
                         <%String id = request.getParameter("sid");
                         String name = request.getParameter("sname");
 out.println("<p>Course ID:  "+id+ "</p><br>");
  out.println("<p>Course Name: "+name+ "</p><br>");
%>
                        
                        
  
    <h2>Student List</h2>
    
   
   <%@ page import="java.sql.*" %>
    <% try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
    
      Connection con2=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");

  PreparedStatement pstmt2=null; 
  String dele = request.getParameter("dele");
   
        pstmt2=con2.prepareStatement("delete from studentcourse where StudentID=? and CourseID=? "); 
        pstmt2.setString(1, dele);
        pstmt2.setString(2, id);
   
pstmt2.executeUpdate();
     
          ResultSet rs2=pstmt2.executeQuery();
     
      
       
    }
    catch(Exception e){
        
    }
    %>
    <%
        try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
     Connection con1=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
    
     PreparedStatement pstmt1=null; 

 
        pstmt1=con1.prepareStatement("select * from student S, course C, studentcourse SC where S.StudentID = SC.StudentID and SC.CourseID = C.CourseID and C.CourseID = ?"); 
        pstmt1.setString(1, id);
      
   

        ResultSet rs1=pstmt1.executeQuery();
       
     
        out.println("<div>");
        out.println("<table>");
        out.println("<tr>");
        out.println("<th>Student ID</th>");
        out.println("<th>Student Name</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");
        
        while(rs1.next()){
           
            out.println("<tr name=courseID_stu>");
            %>
            
   
            <td>  <%=rs1.getInt("StudentID")%></td>
            <td> <%=rs1.getString("StudentName")%></td>
            <td> <a href="view.jsp?sname=<%=rs1.getString("CourseName")%>&sid=<%=rs1.getInt("CourseID")%>&dele=<%=rs1.getInt("StudentID")%>">Remove</a>
            
            
            </tr>
            <%
        }
        
        out.println("</table>");
     
        out.println("</div>");
       
    }
    catch(Exception e){
        
    }
    %>
    
    
    
    
    <!--delete section-->
    
     
    <hr>
    <a href="../index.jsp">homepage</a>
</html>
