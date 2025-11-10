package org.apache.jsp.ex2;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import org.w3c.dom.*;
import javax.xml.parsers.*;

public final class parsingxml_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {


  public boolean isTextNode(Node n){
    return n.getNodeName().equals("#text");
  }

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
      out.write("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\"\n");
      out.write("   \"http://www.w3.org/TR/html4/loose.dtd\">\n");
      out.write("\n");

  DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
  DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
  ServletContext servletcontext = getServletContext();
  String filepath = servletcontext.getRealPath("/ex2/Webclass.xml");
  Document doc = docBuilder.parse(filepath);

      out.write('\n');
      out.write("\n");
      out.write("<html>\n");
      out.write("  <head><title>Parsing of xml using DOM Parser</title></head>\n");
      out.write("  <body style=\"text-align: center;\">    \n");
      out.write("    <h2><font color='red'>Student of Web Class</font></h2>\n");
      out.write("    <table style=\"display: flex; justify-content: center;\" border=\"2\">\n");
      out.write("      <tr>\n");
      out.write("        <th>Name of Student</th>\n");
      out.write("        <th>ID Number</th>\n");
      out.write("        <th>Date of Birth</th>\n");
      out.write("        <th>City</th>\n");
      out.write("      </tr>\n");
      out.write("        ");

          Element  element = doc.getDocumentElement(); 
          NodeList personNodes = element.getChildNodes();     
          for (int i=0; i<personNodes.getLength(); i++){
            Node stu = personNodes.item(i);
            if (isTextNode(stu))
              continue;
            NodeList NameDOBCity = stu.getChildNodes(); 
        
      out.write("\n");
      out.write("      <tr>\n");
      out.write("        ");

          for (int j=0; j<NameDOBCity.getLength(); j++ ){
            Node node = NameDOBCity.item(j);
            if ( isTextNode(node)) 
              continue;
        
      out.write("\n");
      out.write("        <td>");
      out.print( node.getFirstChild().getNodeValue() );
      out.write("</td>\n");
      out.write("        ");
}
      out.write("\n");
      out.write("      </tr>\n");
      out.write("        ");
}
      out.write("\n");
      out.write("    </table>\n");
      out.write("  </body>\n");
      out.write("</html>\n");
      out.write("\n");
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
