package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.io.*;

public final class updateAdminStatus_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/plain;charset=UTF-8");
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
      out.write('\n');

    String idStr = request.getParameter("id");
    String adminStatusParam = request.getParameter("adminStatus"); // "Approved" ya "Declined"

    if(idStr == null || adminStatusParam == null){
        out.print("Error: Missing parameters");
        return;
    }

    int requestId = Integer.parseInt(idStr);

    Connection con = null;
    PreparedStatement ps = null;

    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root","root"
        );

        // ✅ Agar adminStatus = Approved → pehle seller tables update kare
        if(adminStatusParam.equals("Approved")){

            // Call ProcessOrder.jsp logic manually using internal include
            // (Optional: You can refactor ProcessOrder.jsp logic into a Java class for reusability)
            // Yaha simplified call using JSP include
            StringWriter sw = new StringWriter();
            pageContext.include("ProcessOrder.jsp", sw);

            String processResult = sw.toString().trim();

            if(processResult.startsWith("Success")){
                // ✅ Seller tables updated successfully → update admin status
                ps = con.prepareStatement("UPDATE admin_confirmations SET status='Approved' WHERE id=?");
                ps.setInt(1, requestId);
                ps.executeUpdate();
                out.print("Admin status updated to Approved successfully");
            } else {
                // ❌ Seller update failed → admin status NOT updated
                out.print("Cannot approve admin status. ProcessOrder.jsp error: " + processResult);
            }

        } else if(adminStatusParam.equals("Declined")){
            // If admin declines → just update admin status
            ps = con.prepareStatement("UPDATE admin_confirmations SET status='Declined' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            out.print("Admin status updated to Declined");
        } else {
            out.print("Invalid adminStatus value");
        }

    } catch(Exception e){
        out.print("Error in updateAdminStatus.jsp: " + e.getMessage());
    } finally {
        try{ if(ps != null) ps.close(); } catch(Exception ex){}
        try{ if(con != null) con.close(); } catch(Exception ex){}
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
