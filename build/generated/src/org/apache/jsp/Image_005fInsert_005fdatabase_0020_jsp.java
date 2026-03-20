package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

public final class Image_005fInsert_005fdatabase_0020_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <title>Upload Result</title>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");

    String message = "";

    // Check if form is multipart
    if (request.getContentType() != null && request.getContentType().toLowerCase().startsWith("multipart/")) {
        try {
            String product_name = request.getParameter("product_name");
            String seller_name = request.getParameter("seller_name");

            Part filePart = request.getPart("image");

            if (filePart != null && filePart.getSize() > 0) {

                // Extract file name
                String fileName = filePart.getSubmittedFileName();

                // Folder path: Photos/<seller_name>/
                String savePath = application.getRealPath("") + File.separator + "Photos" + File.separator + seller_name;
                File dir = new File(savePath);
                if (!dir.exists()) dir.mkdirs();

                // Save the file
                String filePath = savePath + File.separator + fileName;
                filePart.write(filePath);

                // Prepare database fields
                String relativePath = "Photos\\" + seller_name + "\\" + fileName;
                String nameField = seller_name + "_" + fileName;

                // Connect to database
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false",
                    "root", "root"
                );

                // Insert query
                String sql = "INSERT INTO images (path, name, product_name) VALUES (?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, relativePath);
                ps.setString(2, nameField);
                ps.setString(3, product_name);

                int row = ps.executeUpdate();

                if (row > 0) {
                    message = "✅ Image uploaded successfully!<br>File saved at: " + relativePath;
                } else {
                    message = "❌ Database insert failed!";
                }

                ps.close();
                conn.close();

            } else {
                message = "⚠️ No file selected!";
            }

        } catch (Exception e) {
            message = "❌ Error: " + e.getMessage();
            e.printStackTrace();
        }
    } else {
        message = "⚠️ Form must use enctype=\"multipart/form-data\"!";
    }

      out.write("\n");
      out.write("\n");
      out.write("<h3>");
      out.print( message );
      out.write("</h3>\n");
      out.write("<p><a href=\"Imageform.jsp\">⬅ Go Back</a></p>\n");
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
