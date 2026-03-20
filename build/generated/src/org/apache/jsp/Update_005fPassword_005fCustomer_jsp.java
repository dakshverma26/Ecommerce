package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.io.*;

public final class Update_005fPassword_005fCustomer_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html; charset=UTF-8");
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
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Profile Update Status</title>\n");
      out.write("    <script src=\"https://cdn.tailwindcss.com\"></script>\n");
      out.write("    <style>\n");
      out.write("        body { font-family: 'Inter', sans-serif; background-color: #f0f8ff; }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body class=\"min-h-screen flex items-center justify-center p-4\">\n");
      out.write("\n");
      out.write("    ");

        // --- 1. Define Database Configuration (Aligned with Customer_Profile.jsp) ---
        final String DB_URL = "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false";
        final String DB_USER = "root";
        final String DB_PASS = "root";
        final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

        // --- 2. Retrieve User Inputs from the form/request ---
        // 'oldEmail' is the identifier from the hidden field in the Customer_Profile form
        String oldEmail = request.getParameter("oldEmail");
        String newName = request.getParameter("name");
        String newCNo = request.getParameter("cno");
        String newPassword = request.getParameter("password"); // Optional new password

        // Use a variable to store the result message
        String message = "";
        String messageColor = "text-gray-600"; // Default color
        
        Connection conn = null;
        PreparedStatement stmt = null;
        
        boolean isPasswordUpdated = (newPassword != null && !newPassword.trim().isEmpty());

        try {
            // Basic Input Validation for mandatory fields
            if (oldEmail == null || oldEmail.trim().isEmpty() || newName == null || newName.trim().isEmpty() || newCNo == null || newCNo.trim().isEmpty()) {
                message = "Error: Email ID, Name, and Contact Number are required.";
                messageColor = "text-red-500";
            } else {
                
                // --- 3. Hashing (MANDATORY in real apps) ---
                // 🚨🚨🚨 SECURITY CRITICAL STEP: 
                // If a new password is provided, it MUST be securely HASHED here.
                String passwordToStore = newPassword; 

                Class.forName(DB_DRIVER);
                conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                
                String sql;
                
                if (isPasswordUpdated) {
                    // Update Name, C_No, and Password
                    sql = "UPDATE bregister SET Name = ?, C_No = ?, Password = ? WHERE Email_id = ?";
                    stmt = conn.prepareStatement(sql);
                    stmt.setString(1, newName);
                    stmt.setString(2, newCNo);
                    stmt.setString(3, passwordToStore); // Should be HASHED
                    stmt.setString(4, oldEmail);
                    message += "Profile updated, and password successfully changed! ";
                } else {
                    // Only update Name and C_No
                    sql = "UPDATE bregister SET Name = ?, C_No = ? WHERE Email_id = ?";
                    stmt = conn.prepareStatement(sql);
                    stmt.setString(1, newName);
                    stmt.setString(2, newCNo);
                    stmt.setString(3, oldEmail);
                    message += "Profile updated (Name and Contact No)! ";
                }

                // --- 4. Execute Update ---
                int rowsAffected = stmt.executeUpdate();

                if (rowsAffected > 0) {
                    // Update session attributes if the email was changed (though your form currently doesn't allow email change)
                    session.setAttribute("Customer_name", oldEmail); // Ensure the session remains valid
                    messageColor = "text-green-600";
                } else {
                    message = "Error: Update failed. Customer profile not found or data was the same.";
                    messageColor = "text-yellow-600";
                }
            }
        } catch (ClassNotFoundException e) {
            message = "JDBC Driver not found. Check your environment setup.";
            messageColor = "text-red-700";
            e.printStackTrace();
        } catch (SQLException e) {
            message = "A database error occurred: " + e.getMessage();
            messageColor = "text-red-700";
            e.printStackTrace();
        } catch (Exception e) {
            message = "An unexpected error occurred: " + e.getMessage();
            messageColor = "text-red-700";
            e.printStackTrace();
        } finally {
            // --- 5. Close Resources in finally block ---
            if (stmt != null) try { stmt.close(); } catch (SQLException ignore) {}
            if (conn != null) try { conn.close(); } catch (SQLException ignore) {}
        }
    
      out.write("\n");
      out.write("\n");
      out.write("    <!-- Tailwind CSS Styled Results Display -->\n");
      out.write("    <div class=\"w-full max-w-md bg-white p-8 rounded-xl shadow-2xl border border-gray-100 text-center\">\n");
      out.write("        <h1 class=\"text-3xl font-extrabold text-gray-800 mb-6\">Profile Update</h1>\n");
      out.write("        \n");
      out.write("        <!-- Display the result message from the JSP scriptlet -->\n");
      out.write("        ");
 if (!message.isEmpty()) { 
      out.write("\n");
      out.write("            <div id=\"statusMessage\" class=\"p-6 mb-6 rounded-lg font-bold ");
      out.print( messageColor );
      out.write(" \n");
      out.write("                                         ");
      out.print( messageColor.contains("green") ? "bg-green-100 border-green-300" : (messageColor.contains("red") ? "bg-red-100 border-red-300" : "bg-yellow-100 border-yellow-300") );
      out.write(" border-2\">\n");
      out.write("                ");
      out.print( message );
      out.write("\n");
      out.write("            </div>\n");
      out.write("        ");
 } 
      out.write("\n");
      out.write("\n");
      out.write("        <a href=\"Customer_Profile.jsp\" \n");
      out.write("           class=\"inline-block py-2 px-6 border border-transparent rounded-lg shadow-md text-sm font-medium text-white \n");
      out.write("                  bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 \n");
      out.write("                  transition duration-150 transform hover:scale-[1.01]\">\n");
      out.write("            ← Back to Profile\n");
      out.write("        </a>\n");
      out.write("        \n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("</body>\n");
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
