package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.util.*;

public final class Customer_005fProfile_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write(" \n");

    // Check if logout is requested
    String action = request.getParameter("action");
    if ("logout".equals(action)) {
        session = request.getSession(false);
        if (session != null) {
            // --- CRITICAL CHANGE: REMOVE ONLY THE SPECIFIC ATTRIBUTE ---
            session.removeAttribute("Customer_name"); 
            // NOTE: The rest of the session remains active, but the user is logged out.
            // If you are using "Customer_name" for all login checks, this is sufficient.
        }
        // Redirect to login page
        response.sendRedirect("BuyerLog.jsp"); 
        return;
    }

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Customer Profile</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: Poppins, sans-serif;\n");
      out.write("            background: linear-gradient(135deg, #f0f8ff, #e0f7fa);\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            min-height: 100vh;\n");
      out.write("            margin: 0;\n");
      out.write("        }\n");
      out.write("        .profile-container {\n");
      out.write("            background: #fff;\n");
      out.write("            padding: 40px;\n");
      out.write("            border-radius: 15px;\n");
      out.write("            box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);\n");
      out.write("            width: 100%;\n");
      out.write("            max-width: 450px;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("        h2 {\n");
      out.write("            color: #007bff;\n");
      out.write("            margin-bottom: 30px;\n");
      out.write("            font-size: 24px;\n");
      out.write("        }\n");
      out.write("        .form-group {\n");
      out.write("            text-align: left;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("        .form-group label {\n");
      out.write("            display: block;\n");
      out.write("            font-weight: 600;\n");
      out.write("            margin-bottom: 5px;\n");
      out.write("            color: #333;\n");
      out.write("        }\n");
      out.write("        .form-group input {\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 10px;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            box-sizing: border-box;\n");
      out.write("            font-size: 16px;\n");
      out.write("        }\n");
      out.write("        .form-group input[readonly] {\n");
      out.write("            background-color: #f5f5f5;\n");
      out.write("            cursor: default;\n");
      out.write("        }\n");
      out.write("        .btn-update {\n");
      out.write("            background-color: #28a745;\n");
      out.write("            color: white;\n");
      out.write("            border: none;\n");
      out.write("            padding: 12px 25px;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            font-size: 18px;\n");
      out.write("            transition: background-color 0.3s;\n");
      out.write("            width: 100%;\n");
      out.write("            margin-top: 10px;\n");
      out.write("        }\n");
      out.write("        .btn-update:hover {\n");
      out.write("            background-color: #1e7e34;\n");
      out.write("        }\n");
      out.write("        .btn-back {\n");
      out.write("            display: block;\n");
      out.write("            margin-top: 20px;\n");
      out.write("            color: #007bff;\n");
      out.write("            text-decoration: none;\n");
      out.write("            font-weight: 500;\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("    <script>\n");
      out.write("            function destroySessionAndRedirect()\n");
      out.write("            {\n");
      out.write("            // redirect to same page with ?action=logout to trigger the server-side logic\n");
      out.write("            window.location.href = 'Customer_Profile.jsp?action=logout';\n");
      out.write("            }\n");
      out.write("    </script>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");

    // NOTE: This line assumes "Customer_name" holds the Email_id for the DB query. 
    // If "Customer_name" holds the actual name, you need to use the email stored elsewhere (e.g., in a separate session variable like "customerEmail").
    String customerEmail = (String) session.getAttribute("Customer_name"); 
    String name = "";
    String cNo = "";
    String password = ""; 

    if (customerEmail == null) {
        // If email is not in session, redirect to login
        response.sendRedirect("BuyerLog.jsp");
        return;
    }

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        // 1. Load Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2. Establish Connection (Adjust Database name if necessary)
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root", "root"
        );

        // 3. Prepare SQL Statement
        String sql = "SELECT Name, C_No, Password FROM bregister  WHERE Email_id = ?";
        ps = con.prepareStatement(sql);
        ps.setString(1, customerEmail);

        // 4. Execute Query
        rs = ps.executeQuery();

        if (rs.next()) {
            // Retrieve data
            name = rs.getString("Name");
            cNo = rs.getString("C_No");
            password = rs.getString("Password"); 
        } else {
            // Customer record not found
            out.println("<p style='color:red;'>Error: Customer profile not found!</p>");
            return;
        }

    } catch (Exception e) {
        out.println("<div class='profile-container'><p style='color:red;'>Database Error: " + e.getMessage() + "</p></div>");
        // Log the error (e.printStackTrace() in a real application)
        return;
    } finally {
        // 5. Close Resources
        try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
        try { if (ps != null) ps.close(); } catch (SQLException ignored) {}
        try { if (con != null) con.close(); } catch (SQLException ignored) {}
    }

      out.write("\n");
      out.write("\n");
      out.write("<div class=\"profile-container\">\n");
      out.write("    <h2>👤 Edit Customer Profile</h2>\n");
      out.write("\n");
      out.write("    <form action=\"Update_Password_Customer.jsp\" method=\"post\">\n");
      out.write("        \n");
      out.write("        <div class=\"form-group\">\n");
      out.write("            <label for=\"email\">Email ID</label>\n");
      out.write("            <input type=\"email\" id=\"email\" name=\"email\" value=\"");
      out.print( customerEmail );
      out.write("\" readonly>\n");
      out.write("            <input type=\"hidden\" name=\"oldEmail\" value=\"");
      out.print( customerEmail );
      out.write("\">\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"form-group\">\n");
      out.write("            <label for=\"name\">Name</label>\n");
      out.write("            <input type=\"text\" id=\"name\" name=\"name\" value=\"");
      out.print( name );
      out.write("\" required>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"form-group\">\n");
      out.write("            <label for=\"cno\">Contact Number (C_No)</label>\n");
      out.write("            <input type=\"text\" id=\"cno\" name=\"cno\" value=\"");
      out.print( cNo );
      out.write("\" required>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <div class=\"form-group\">\n");
      out.write("            <label for=\"password\">New Password</label>\n");
      out.write("            <!-- Important: This is a poor security practice, use password hashing in production. -->\n");
      out.write("            <input type=\"password\" id=\"password\" name=\"password\" placeholder=\"Leave blank to keep current password\">\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <button type=\"submit\" class=\"btn-update\">Update Profile</button>\n");
      out.write("    </form>\n");
      out.write("    \n");
      out.write("    <a href=\"Customer_interface.jsp\" class=\"btn-back\">← Back to Shopping</a>\n");
      out.write("    <br><br>\n");
      out.write("    <button class=\"btn\" onclick=\"destroySessionAndRedirect()\">Logout</button>\n");
      out.write("\n");
      out.write("</div>\n");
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
