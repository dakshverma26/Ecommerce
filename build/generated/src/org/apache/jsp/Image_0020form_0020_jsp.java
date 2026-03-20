package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Image_0020form_0020_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Upload Product Image</title>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <h2>Upload Product Image</h2>\n");
      out.write("\n");
      out.write("    <!-- IMPORTANT: method=\"post\" and enctype present, action exact filename (no trailing space) -->\n");
      out.write("    <form action=\"Image_Insert_database.jsp\" method=\"post\" enctype=\"multipart/form-data\">\n");
      out.write("        <label>Product Name:</label><br>\n");
      out.write("        <input type=\"text\" name=\"product_name\" required><br><br>\n");
      out.write("\n");
      out.write("        <label>Seller Name:</label><br>\n");
      out.write("        <input type=\"text\" name=\"Seller\" required><br><br>\n");
      out.write("\n");
      out.write("        <label>Select Image:</label><br>\n");
      out.write("        <input type=\"file\" name=\"image\" accept=\"image/*\" required><br><br>\n");
      out.write("\n");
      out.write("        <input type=\"submit\" value=\"Upload\">\n");
      out.write("    </form>\n");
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
