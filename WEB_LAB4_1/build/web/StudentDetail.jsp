<%-- 
    Document   : index
    Created on : 07-Mar-2023, 23:55:25
    Author     : mac
--%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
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
    
    
    <h3>Register Courses:</h3><br>
    
    <%@ page import="java.sql.*" %>
    <% try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
     Connection con1=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
     PreparedStatement pstmt1=null; 
       
     
        Object studentID = session.getAttribute("login");
        courseID=request.getParameter("optionname");
        
        String studentId = String.valueOf(studentID);
  
        pstmt1=con.prepareStatement("select * from student S, course C, studentcourse SC where S.StudentID = SC.StudentID and SC.CourseID = C.CourseID and S.StudentID = ?"); 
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
            out.println("<form metod=post>");
            out.println("<tr> ");
            
            out.println("<td name=courseID_stu value="+rs1.getInt("CourseID")+">"+ rs1.getInt("CourseID")+"</td>");
            out.println("<td>"+ rs1.getString("CourseName")+"</td>");
            out.println("<td><input name=deletecourse type=submit value=delete ></td");
            out.println("</tr>");
            out.println("</form>");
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
       
        pstmt1=con.prepareStatement("insert into studentcourse value (?,?)"); 
        pstmt1.setString(1, studentId);
        pstmt1.setString (2,courseID);
   
        pstmt1.executeUpdate();
        ResultSet rs1=pstmt1.executeQuery();
        
     
       
}
    }
    catch(Exception e){
        
    }
    %>    
     <%
    
try{
       
        Class.forName("com.mysql.cj.jdbc.Driver");
    
     Connection con1=DriverManager.getConnection("jdbc:mysql://localhost:3306/web_lab4","root","root");
     PreparedStatement pstmt1=null; 
       
     if(request.getParameter("deletecourse")!=null) {
        String CourseID_stu;
        String convert;
        Object studentID = session.getAttribute("login");
        CourseID_stu=request.getParameter("courseID_stu");
           out.print(CourseID_stu);
        String studentId = String.valueOf(studentID);
       // CourseID_stu = Int.valueOf(convert);
       
        pstmt1=con.prepareStatement("delete from studentcourse where StudentID=? and CourseID =? "); 
        pstmt1.setString(1, studentId);
        pstmt1.setString(2,CourseID_stu);

        pstmt1.executeQuery();
        ResultSet rs1=pstmt1.executeQuery();
        
     
       
}
    }
    catch(Exception e){
        
    }
    %>    
    
    
    <hr>
    <a href="CourseRegistration.jsp">homepage</a>
            
    
    

</body>
</html>