package org.apache.jsp.META_002dINF;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Form_005flab2_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html; charset=ISO-8859-1");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\r\n");
      out.write("<!DOCTYPE html>\r\n");
      out.write("<html lang=\"en\">\r\n");
      out.write("<head>\r\n");
      out.write("    <meta charset=\"UTF-8\">\r\n");
      out.write("    <meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\">\r\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n");
      out.write("    <link rel=\"stylesheet\" href=\"./style.css\" />\r\n");
      out.write("    <title>Document</title>\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("    <section class=\"form-web\">\r\n");
      out.write("        <div class=\"form-web__title\">\r\n");
      out.write("            <h2 class=\"form-web__title--big\">\r\n");
      out.write("                School of Comouter Scirnce & Engineering\r\n");
      out.write("            </h2>\r\n");
      out.write("        </div>\r\n");
      out.write("        <hr width=\"100%\" size=\"1px\"color=\"#777777\" />\r\n");
      out.write("            <h3>Register Form</h3>\r\n");
      out.write("        <div class=\"form-web__details\">\r\n");
      out.write("            <form class=\"form\"  method=\"post\" action=\"Result.jsp\"> \r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <label for=\"name\" class=\"form__label\">Full name</label>\r\n");
      out.write("                    <input id=\"name\" name=\"name\" type=\"text\" class=\"form__input\"  required>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <label for=\"id\" class=\"form__label\">ID</label>\r\n");
      out.write("                    <input id=\"id\" name=\"id\" type=\"text\" class=\"form__input\" required>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <label for=\"email\" class=\"form__label\">Email</label>\r\n");
      out.write("                    <input id=\"email\" name=\"email\" type=\"email\" class=\"form__input\" required>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <div class=\"form__radio-group\">\r\n");
      out.write("                        <label for=\"gender\" class=\"form__radio-title\">\r\n");
      out.write("                            Gender\r\n");
      out.write("                        </label>\r\n");
      out.write("                        <input type=\"radio\" class=\"form__radio-input\" id=\"male\" name=\"gender\" value=\"Male\">\r\n");
      out.write("                        <label for=\"male\" class=\"form__radio-label\">\r\n");
      out.write("                            <span class=\"form__radio-button\"></span>\r\n");
      out.write("                            Male\r\n");
      out.write("                        </label>\r\n");
      out.write("                        <input type=\"radio\" class=\"form__radio-input\" id=\"female\" name=\"gender\"value=\"Female\" >\r\n");
      out.write("                        <label for=\"female\" class=\"form__radio-label\">\r\n");
      out.write("                            <span class=\"form__radio-button\"></span>\r\n");
      out.write("                            Female\r\n");
      out.write("                        </label>\r\n");
      out.write("                    </div>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <Label for=\"dropdown\" class=\"form__label\">Fiel of study</Label>\r\n");
      out.write("                    <SELECT class=\"dropdown-list\" name=\"study\">\r\n");
      out.write("                        <OPTION VALUE=\"DS\">DS\r\n");
      out.write("                        <OPTION VALUE=\"CS\">CS\r\n");
      out.write("                        <OPTION VALUE=\"CE\">CE\r\n");
      out.write("                    </SELECT>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <div class=\"form__group--title\">\r\n");
      out.write("                        <Label for=\"checkbox\" class=\"form__label\">list of subjects</Label>\r\n");
      out.write("                    </div>\r\n");
      out.write("                    <div class=\"form__group--details\">\r\n");
      out.write("                        <input type=\"checkbox\" id=\"sub1\" name=\"sub1\" value=\"Principle of EE1\">\r\n");
      out.write("                        <label for=\"sub1\"> Principle of EE1</label><br>\r\n");
      out.write("                        <input type=\"checkbox\" id=\"sub2\" name=\"sub2\" value=\"Computer Network\">\r\n");
      out.write("                        <label for=\"sub2\"> Computer Network</label><br>\r\n");
      out.write("                        <input type=\"checkbox\" id=\"sub3\" name=\"sub3\" value=\"Web Applocation Development\">\r\n");
      out.write("                        <label for=\"sub3\"> Web Applocation Development</label><br>\r\n");
      out.write("                        <input type=\"checkbox\" id=\"sub4\" name=\"sub4\" value=\"Object Oriented Programing\">\r\n");
      out.write("                        <label for=\"sub4\"> Object Oriented Programing</label><br>\r\n");
      out.write("                        <input type=\"checkbox\" id=\"sub5\" name=\"sub5\" value=\"Computer Graphics\">\r\n");
      out.write("                        <label for=\"sub5\"> Computer Graphics</label><br><br>\r\n");
      out.write("                    </div>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <div class=\"form__text2\">\r\n");
      out.write("                        <label for=\"w3review\">Comment</label>\r\n");
      out.write("                        <textarea id=\"w3review\" name=\"w3review\" rows=\"4\" cols=\"50\">\r\n");
      out.write("                        </textarea>\r\n");
      out.write("                    </div>\r\n");
      out.write("                </div>\r\n");
      out.write("                <div class=\"form__group\">\r\n");
      out.write("                    <input type=\"Submit\" value= Submit>\r\n");
      out.write("                    <button class=\"Cancel\">Cancel</button>\r\n");
      out.write("                </div>\r\n");
      out.write("            </form>\r\n");
      out.write("        </div>\r\n");
      out.write("    </section>\r\n");
      out.write("\r\n");
      out.write("</body>\r\n");
      out.write("\r\n");
      out.write("</html>");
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
