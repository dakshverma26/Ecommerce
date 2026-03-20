package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Imageform_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            background: #f2f2f2;\n");
      out.write("            padding: 40px;\n");
      out.write("        }\n");
      out.write("        form {\n");
      out.write("            background: white;\n");
      out.write("            padding: 25px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            width: 400px;\n");
      out.write("            margin: auto;\n");
      out.write("            box-shadow: 0 2px 8px rgba(0,0,0,0.2);\n");
      out.write("        }\n");
      out.write("        h2 { text-align: center; color: #333; }\n");
      out.write("        input[type=\"text\"], input[type=\"file\"] {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 8px;\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("        }\n");
      out.write("        input[type=\"submit\"] {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            border: none;\n");
      out.write("            background: #4CAF50;\n");
      out.write("            color: white;\n");
      out.write("            font-size: 16px;\n");
      out.write("            border-radius: 5px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("        input[type=\"submit\"]:hover { background: #45a049; }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<h2>? Upload Product Image</h2>\n");
      out.write("\n");
      out.write("<form action=\"Images\" method=\"post\" enctype=\"multipart/form-data\">\n");
      out.write("    <label>Select Image:</label>\n");
      out.write("    <input type=\"file\" name=\"image\" accept=\"image/*\" required>\n");
      out.write("\n");
      out.write("    <label>Product Name:</label>\n");
      out.write("    <input type=\"text\" name=\"Product_name\" placeholder=\"Enter Product Name\" required>\n");
      out.write("\n");
      out.write("    <label>Seller Name:</label>\n");
      out.write("    <input type=\"text\" name=\"Seller_name\" placeholder=\"Enter Seller Name\" required>\n");
      out.write("\n");
      out.write("    <input type=\"submit\" value=\"Upload\">\n");
      out.write("</form>\n");
      out.write("\n");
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
