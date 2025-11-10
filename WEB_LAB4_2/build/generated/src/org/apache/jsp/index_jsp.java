package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.DriverManager;
import java.sql.ResultSet;
import com.mysql.cj.xdevapi.Statement;
import java.sql.Connection;
import java.sql.*;

public final class index_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html;charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <h1>Course Registration Demo</h1>\n");
      out.write("        <hr>\n");
      out.write("        <form method=\"post\" name=\"myform\">\n");
      out.write("            <div>\n");
      out.write("                <label>Student ID </label>\n");
      out.write("                 <input type=\"text\" name=\"txt_studentID\" />\n");
      out.write("                 <input class=\"button\" type=\"submit\" name=\"btn_login\" value= Login>\n");
      out.write("            </div>\n");
      out.write("            \n");
      out.write("        </form>\n");
      out.write("        <h3>Manager</h3>\n");
      out.write("        <a href=\"load\">Student Manager</a><br>\n");
      out.write("        <a href=\"./load1\">Course Manager</a>\n");
      out.write("\n");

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
            response.sendRedirect("Student/view.jsp"); 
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
	
      out.write("\n");
      out.write("   \n");
      out.write("    </body>\n");
      out.write("</html>\n");
      out.write("\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
