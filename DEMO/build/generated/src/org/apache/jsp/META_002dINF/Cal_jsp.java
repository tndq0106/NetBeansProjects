package org.apache.jsp.META_002dINF;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;
import java.lang.*;

public final class Cal_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>Calculation Page</title>\n");
      out.write("    </head>\n");
      out.write("    <body bgcolor=\"pink\">\n");
      out.write("    <center>\n");
      out.write("        <h1>Calculation!</h1>\n");
      out.write("        <hr> \n");
      out.write("        <form action=\"Cal.jsp\" method=\"post\">\n");
      out.write("            <label for=\"num1\"><b>Number 1</b></label>\n");
      out.write("            <input type=\"text\" name =\"num1\"><br><br>\n");
      out.write("            <label for = \"num2\"><b>Number 2</b></label>\n");
      out.write("            <input type=\"text\" name=\"num2\"><br><br>\n");
      out.write("            <input type =\"radio\" name = \"r1\" value=\"Add\">+ \n");
      out.write("            <input type = \"radio\" name = \"r1\" value=\"Sub\">- \n");
      out.write("            <input type=\"radio\" name=\"r1\" value =\"mul\">*\n");
      out.write("            <input type = \"radio\" name=\"r1\" value=\"div\">/<br><br>\n");
      out.write("            <input type=\"submit\" name=\"Submit\" value=\"Compute\"> <br><br>\n");
      out.write("            </center>\n");
      out.write("        </form>\n");
      out.write("    ");

        if (request.getParameter("Submit") != null) {
            int num1 = Integer.parseInt(request.getParameter("num1"));
            int num2 = Integer.parseInt(request.getParameter("num2"));
            String operation = request.getParameter("r1");
            if (operation.equals("Add")) {
                int add = num1 + num2;
                out.println("<center>" + "Addition is: " + add + "</center>");
            } else if (operation.equals("Sub")) {
                int sub = num1 - num2;
                out.println("<center>" + "Substraction is: " + sub + "</center>");
            } else if (operation.equals("mul")) {
                int mul = num1 * num2;
                out.println("<center>" + "Multiplication is: " + mul + "</center>");
            } else if (operation.equals("div")) {
                int div = num1 / num2;
                if (num1 >= num2) {
                    out.println("<center>" + "Division is: " + div + "</center>");
                } else {
                    out.println("<center> The division cannot be performed </center>");
                }
            }
        }
    
      out.write("\n");
      out.write("    </center>\n");
      out.write("</body>\n");
      out.write("</html>\n");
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
