package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.io.*;
import java.sql.*;

public final class Delete_005fProduct_005fdatabase_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write('\n');

    session = request.getSession(false);
    if (session == null || session.getAttribute("Email") == null) {
        response.sendRedirect("Sellerlog.jsp");
        return;
    }

    String seller = ((String) session.getAttribute("Email")).replaceAll("@gmail.com", "").toUpperCase().trim();
    String sellerSafe = seller.replaceAll("[^a-zA-Z0-9]", "_");

    String idStr = request.getParameter("id");
    String imagePath = request.getParameter("imagePath");

    if (idStr == null || idStr.isEmpty()) {
        out.print("Invalid Product!");
        return;
    }

    int id = Integer.parseInt(idStr);

    // ? FIX: Use absolute base path to the web folder
    if (imagePath != null && !imagePath.isEmpty()) {
        String basePath = "C:\\Users\\DAKSH\\OneDrive\\Documents\\NetBeansProjects\\Minor_Project\\web\\";
        String realPath = basePath + imagePath.replace("/", File.separator);
        File file = new File(realPath);
        if (file.exists()) {
            boolean deleted = file.delete();
            out.println("Image deleted: " + deleted);
        } else {
            out.println("File not found: " + realPath);
        }
    }

    // Delete from DB
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Seller?useSSL=false", "root", "root");
        String query = "DELETE FROM seller_" + sellerSafe + " WHERE id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);
        int result = ps.executeUpdate();

        if (result > 0) {
            out.print("<script>alert('Product deleted successfully!'); window.location='View_Products.jsp';</script>");
        } else {
            out.print("<script>alert('Delete failed!'); window.location='View_Products.jsp';</script>");
        }

        ps.close();
        con.close();
    } catch (Exception e) {
        out.print("Error: " + e.getMessage());
    }

      out.write('\n');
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
