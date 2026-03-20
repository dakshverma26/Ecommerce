package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;

public final class Seller_005fInterface_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write(" \n");

    // Check if logoutis called  is requested
    String action = request.getParameter("action");
    if ("logout".equals(action)) {
         session = request.getSession(false);
        if (session != null) {
            session.invalidate(); // destroy session
        }
        response.sendRedirect("Sellerlog.jsp"); // redirect to login page
        return;
    }

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Seller Dashboard</title>\n");
      out.write("    <style>\n");
      out.write("        /* Basic page setup */\n");
      out.write("        body {\n");
      out.write("            margin: 0;\n");
      out.write("            font-family: \"Poppins\", sans-serif;\n");
      out.write("            background: linear-gradient(135deg, #6dd5ed, #2193b0);\n");
      out.write("            height: 100vh;\n");
      out.write("            display: flex;\n");
      out.write("            align-items: center;\n");
      out.write("            justify-content: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Dashboard container */\n");
      out.write("        .dashboard {\n");
      out.write("            background: #fff;\n");
      out.write("            width: 400px;\n");
      out.write("            padding: 30px;\n");
      out.write("            border-radius: 20px;\n");
      out.write("            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .dashboard h2 {\n");
      out.write("            color: #333;\n");
      out.write("            margin-bottom: 25px;\n");
      out.write("            font-size: 24px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Buttons styling */\n");
      out.write("        .btn {\n");
      out.write("            display: block;\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 14px;\n");
      out.write("            margin: 10px 0;\n");
      out.write("            background: #2193b0;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            font-size: 16px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            transition: 0.3s ease;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .btn:hover {\n");
      out.write("            background: #6dd5ed;\n");
      out.write("            color: #000;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        /* Message box styling */\n");
      out.write("        .message-box {\n");
      out.write("            display: none;\n");
      out.write("            margin-top: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        textarea {\n");
      out.write("            width: 100%;\n");
      out.write("            height: 100px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            padding: 10px;\n");
      out.write("            resize: none;\n");
      out.write("            font-size: 14px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .close-btn {\n");
      out.write("            background: #ff5f6d;\n");
      out.write("            margin-top: 10px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .close-btn:hover {\n");
      out.write("            background: #ff9966;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <div class=\"dashboard\">\n");
      out.write("         ");

        session = request.getSession(false);
        if (session == null || session.getAttribute("Email") == null) {
            response.sendRedirect("Sellerlog.jsp");
            return;
        }
        
      out.write("\n");
      out.write("        <h2>Welcome,  ");
      out.print( ((String)session.getAttribute("Email")).replaceAll("@gmail.com","") );
      out.write("</h2>\n");
      out.write("        <button class=\"btn\" onclick=\"location.href='Seller_Add_Interface.jsp'\">Add Items</button>\n");
      out.write("        <button class=\"btn\" onclick=\"location.href='Delete_List.jsp'\">Delete Items</button>\n");
      out.write("        <button class=\"btn\" onclick=\"location.href='Seller_Interface.jsp'\">Inventory</button>\n");
      out.write("        <button class=\"btn\" onclick=\"location.href='View_Products.jsp'\">View Products</button>\n");
      out.write("        <button class=\"btn\" onclick=\"location.href='View_List_U.jsp'\">Update Product</button>\n");
      out.write("        <button class=\"btn\" onclick=\"destroySessionAndRedirect()\">Logout</button>\n");
      out.write("\n");
      out.write("\n");
      out.write("        <button class=\"btn\" onclick=\"toggleMessageBox()\">Messages</button>\n");
      out.write("\n");
      out.write("        <!-- Hidden Message Box -->\n");
      out.write("        <div class=\"message-box\" id=\"msgBox\">\n");
      out.write("            <textarea placeholder=\"Write your message here...\"></textarea>\n");
      out.write("            <button class=\"btn close-btn\" onclick=\"toggleMessageBox()\">Close</button>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <script>\n");
      out.write("         \n");
      out.write("        function toggleMessageBox() {\n");
      out.write("            const box = document.getElementById('msgBox');\n");
      out.write("            box.style.display = box.style.display === 'block' ? 'none' : 'block';\n");
      out.write("        }\n");
      out.write("        \n");
      out.write("        \n");
      out.write("        function destroySessionAndRedirect() {\n");
      out.write("            // redirect to same page with ?action=logout to destroy session\n");
      out.write("            window.location.href = 'Seller_Interface.jsp?action=logout';\n");
      out.write("        }\n");
      out.write("    </script>\n");
      out.write("    \n");
      out.write("   \n");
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
