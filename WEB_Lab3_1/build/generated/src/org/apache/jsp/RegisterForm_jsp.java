package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class RegisterForm_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<html>\n");
      out.write("    <head>\n");
      out.write("        <meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\">\n");
      out.write("        <title>JSP Page</title>\n");
      out.write("        <link href=\"style3.css\" rel=\"stylesheet\" type=\"text/css\"/>\n");
      out.write("    </head>\n");
      out.write("    <body>\n");
      out.write("        <h1>\n");
      out.write("            School of Computer Science & Engineering\n");
      out.write("        </h1>\n");
      out.write("        <hr>\n");
      out.write("        <h2> Register Form</h2>\n");
      out.write("        <div>\n");
      out.write("            <form class=\"form\"  method=\"post\" action=\"./RegisterCourse\">\n");
      out.write("                <div>\n");
      out.write("                    <label class=\"form-label\" for=\"name\">FullName</label>\n");
      out.write("                    <input id=\"name\" name=\"name\" type=\"text\" />\n");
      out.write("                </div>\n");
      out.write("                <div>\n");
      out.write("                    <label class=\"form-label\" for=\"id\">ID</label>\n");
      out.write("                    <input id=\"id\" name=\"id\" type=\"text\" />\n");
      out.write("                </div>\n");
      out.write("                <div>\n");
      out.write("                    <label class=\"form-label\" for=\"email\">Email</label>\n");
      out.write("                    <input id=\"email\" name=\"email\" type=\"email\" />\n");
      out.write("                </div>\n");
      out.write("                <div>\n");
      out.write("                    <label class=\"form-label\" for=\"gender\" >Gender</label>\n");
      out.write("                        <div class=\"gender-type\">\n");
      out.write("                            \n");
      out.write("                            <input id=\"male\" name=\"gender\" value=\"Male\" type=\"radio\"/>\n");
      out.write("                            <label for=\"male\" class=\"male\">Male</label>\n");
      out.write("                            \n");
      out.write("                            <input id=\"female\" name=\"gender\" value=\"Female\" type=\"radio\"/>\n");
      out.write("                            <label for=\"female\" class=\"female\">Female</label>\n");
      out.write("                        </div>\n");
      out.write("                    \n");
      out.write("                </div>\n");
      out.write("                <div>\n");
      out.write("                    <label class=\"form-label\" for=\"field\">Field of study</label>\n");
      out.write("                    <select name=\"field\">\n");
      out.write("                    <option value=\"CS\">CS</option>\n");
      out.write("                    <option value=\"CS\">CE</option>\n");
      out.write("                    <option value=\"NE\">NE</option>\n");
      out.write("                    </select>\n");
      out.write("                </div>\n");
      out.write("                <div>\n");
      out.write("                    <label for=\"checkbox\" class=\"form-label\"><div>List of subjects</div></label>\n");
      out.write("                    <div class=\"subject\">\n");
      out.write("                        <input type=\"checkbox\" id=\"check1\" name=\"check\" value=\"Principle of EE1\">\n");
      out.write("                        <label for=\"check\"> Principle of EE1</label><br>\n");
      out.write("                        <input type=\"checkbox\" id=\"check2\" name=\"check\" value=\"Computer Network\">\n");
      out.write("                        <label for=\"check\"> Computer Network</label><br>\n");
      out.write("                        <input type=\"checkbox\" id=\"check3\" name=\"check\" value=\"Web Applocation Development\">\n");
      out.write("                        <label for=\"check\"> Web Applocation Development</label><br>\n");
      out.write("                        <input type=\"checkbox\" id=\"check4\" name=\"check\" value=\"Object Oriented Programing\">\n");
      out.write("                        <label for=\"check\"> Object Oriented Programing</label><br>\n");
      out.write("                        <input type=\"checkbox\" id=\"check5\" name=\"check\" value=\"Computer Graphics\">\n");
      out.write("                        <label for=\"check\"> Computer Graphics</label><br><br>\n");
      out.write("                    </div>                \n");
      out.write("                </div>\n");
      out.write("                <div>\n");
      out.write("                    <label class=\"form-label\" for=\"textarea\">Comments</label>\n");
      out.write("                    <textarea id=\"textarea\" name=\"textarea\" row=\"4\" cols=\"50\">\n");
      out.write("                    </textarea>\n");
      out.write("                </div>\n");
      out.write("            \n");
      out.write("            <button>Submit</button>\n");
      out.write("            <input class=\"button\" type=\"reset\" value= Reset>\n");
      out.write("            \n");
      out.write("            </form>\n");
      out.write("        </div>\n");
      out.write("    </body>\n");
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
