package org.apache.jsp.Seller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Seller_005fAdd_005fInterface_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Add Item</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Arial, sans-serif;\n");
      out.write("            background: linear-gradient(135deg, #6dd5ed, #2193b0);\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            height: 100vh;\n");
      out.write("            margin: 0;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-container {\n");
      out.write("            background: #fff;\n");
      out.write("            padding: 30px 40px;\n");
      out.write("            border-radius: 15px;\n");
      out.write("            box-shadow: 0 8px 20px rgba(0,0,0,0.2);\n");
      out.write("            width: 400px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-container h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            margin-bottom: 25px;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-group {\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-group label {\n");
      out.write("            display: block;\n");
      out.write("            margin-bottom: 5px;\n");
      out.write("            font-weight: bold;\n");
      out.write("            color: #555;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-group input {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            font-size: 14px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .form-group input[type=\"file\"] {\n");
      out.write("            padding: 3px;\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        .form-group select {\n");
      out.write("               width: 100%;\n");
      out.write("               padding: 10px;\n");
      out.write("               border-radius: 8px;\n");
      out.write("               border: 1px solid #ccc;\n");
      out.write("               font-size: 14px;\n");
      out.write("               background-color: white;\n");
      out.write("                           }\n");
      out.write("\n");
      out.write("\n");
      out.write("        .submit-btn {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 12px;\n");
      out.write("            background-color: #2193b0;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            font-size: 16px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .submit-btn:hover {\n");
      out.write("            background-color: #6dd5ed;\n");
      out.write("            color: #000;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"form-container\">\n");
      out.write("        ");

          if (session == null || session.getAttribute("Email") == null) {
          response.sendRedirect("Sellerlog.jsp");
          return;
          }
        
      out.write("\n");
      out.write("        <h2>Add New Item ");
      out.print( ((String)session.getAttribute("Email")).replaceAll("@gmail.com","") );
      out.write("</h2>\n");
      out.write("        \n");
      out.write("        <form action=Seller_Add_Database\"\n");
      out.write("      method=\"post\"\n");
      out.write("      enctype=\"multipart/form-data\">\n");
      out.write("\n");
      out.write("        <div class=\"form-group\">\n");
      out.write("                <label for=\"name\">Item Name</label>\n");
      out.write("                <input type=\"text\" name=\"name\" id=\"name\" placeholder=\"Enter item name\" required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("           <label for=\"category\">Category</label>\n");
      out.write("           <select name=\"category\" id=\"category\" required>\n");
      out.write("           <option value=\"\">-- Select Category --</option>\n");
      out.write("           <option value=\"Grocery\">Grocery</option>\n");
      out.write("           <option value=\"Daily Products\">Daily Products</option>\n");
      out.write("           <option value=\"Dairy Products\">Dairy Products</option>\n");
      out.write("           <option value=\"Cosmetics Products\">Cosmetics Products</option>\n");
      out.write("           </select>\n");
      out.write("           </div>\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label for=\"quantity\">Quantity</label>\n");
      out.write("                <input type=\"number\" name=\"quantity\" id=\"quantity\" placeholder=\"Enter quantity\" required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label for=\"image\">Item Image</label>\n");
      out.write("                <input type=\"file\" name=\"image\" id=\"image\" accept=\"image/*\" required>\n");
      out.write("            </div>\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label for=\"price\">Price</label>\n");
      out.write("                <input type=\"number\" name=\"price\" id=\"price\" placeholder=\"Enter price\" required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <div class=\"form-group\">\n");
      out.write("                <label for=\"expiry\">Expiry Date</label>\n");
      out.write("                <input type=\"date\" name=\"expiry\" id=\"expiry\" required>\n");
      out.write("            </div>\n");
      out.write("\n");
      out.write("            <button type=\"submit\" class=\"submit-btn\">Add Item</button>\n");
      out.write("        </form>\n");
      out.write("    </div>\n");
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
