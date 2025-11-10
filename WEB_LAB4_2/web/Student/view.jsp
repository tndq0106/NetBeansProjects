<%-- 
    Document   : view
    Created on : 09-Mar-2023, 01:37:46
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
        <h1>Student's Details</h1>
    <p name="ID">Student ID: <%= session.getAttribute("login")%></p><br>
    <p>Student name: <%= session.getAttribute("name")%></p><br>
    <h2>Select Course</h2>
    <%@ page import="java.sql.*" %>
    <% Class.forName("com.mysql.cj.jdbc.Driver"); 
     Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
    String courseID;
     PreparedStatement pstmt=null; 
     pstmt=con.prepareStatement("select CourseName, CourseID from course"); 
        ResultSet rs=pstmt.executeQuery();
        out.print("<p name = ID" + session.getAttribute("login") +"</p>");
        out.println("<form>");
        out.println("<div>");
        out.println("<label>Course</label>");
        out.println("<select name=optionname>");
        while(rs.next()){
            
            out.println("<option  value=" + rs.getInt("CourseID")+">"+rs.getString("CourseName")+"</option>");
        }
       courseID=request.getParameter("optionname");
        out.println("</select>");
        out.println("<input type=submit name=btn_login value=Add>");
        out.println("</div>");
        out.println("</form>");
        
    %><br>
        <h2>Registered Course</h2>
        <%@ page import="java.sql.*" %>
    <% try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
     Connection con1=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
     PreparedStatement pstmt1=null; 
        String CourseID_stu;
     
        Object studentID = session.getAttribute("login");
        courseID=request.getParameter("optionname");
        
        String studentId = String.valueOf(studentID);
  
        pstmt1=con1.prepareStatement("select * from student S, course C, studentcourse SC where S.StudentID = SC.StudentID and SC.CourseID = C.CourseID and S.StudentID = ?"); 
        pstmt1.setString(1, studentId);
   

        ResultSet rs1=pstmt1.executeQuery();
        
     
        out.println("<div>");
     
        out.println("<table>");
        out.println("<tr>");
        out.println("<th>Course ID</th>");
        out.println("<th>Course Name</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");
        
        while(rs1.next()){
           
            out.println("<tr name=courseID_stu>");
            
            out.println("<td  value="+rs1.getInt("CourseID")+">"+ rs1.getInt("CourseID")+"</td>");
            out.println("<td>"+ rs1.getString("CourseName")+"</td>");
            %>
          <td> <a href="view.jsp?delete=<%=rs1.getInt("CourseID")%>">Remove</a>
        <%
     
            
            
            out.println("</tr>");
            
        }
        
        out.println("</table>");
   
        out.println("</div>");
       
    }
    catch(Exception e){
        
    }
    %>
            
    
    
    <%
    
try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
     Connection con1=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
     PreparedStatement pstmt1=null; 
       
     if(request.getParameter("btn_login")!=null) {
        Object studentID = session.getAttribute("login");
        courseID=request.getParameter("optionname");
        
        String studentId = String.valueOf(studentID);
       
        pstmt1=con1.prepareStatement("insert into studentcourse value (?,?)"); 
        pstmt1.setString(1, studentId);
        pstmt1.setString (2,courseID);
   
        pstmt1.executeUpdate();
        ResultSet rs1=pstmt1.executeQuery();
        
     
       
}
    }
    catch(Exception e){
        
    }
    %>   
    
    <!--delete section-->
    
     <%
    
try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
     Connection con1=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
     PreparedStatement pstmt1=null; 
       
   
        String CourseID_stu;
        String convert;
        Object studentID = session.getAttribute("login");
        CourseID_stu=request.getParameter("delete");
           
        String studentId = String.valueOf(studentID);

       
        pstmt1=con1.prepareStatement("delete from studentcourse where StudentID=? and CourseID=? "); 
        pstmt1.setString(1, studentId);
        pstmt1.setString(2,CourseID_stu);

        pstmt1.executeUpdate();
     
        pstmt1.executeQuery();
        ResultSet rs1=pstmt1.executeQuery();
        
     
       

    }
    catch(Exception e){
        
    }
    %>    
    <hr>
    <a href="../index.jsp">homepage</a>
</html>
