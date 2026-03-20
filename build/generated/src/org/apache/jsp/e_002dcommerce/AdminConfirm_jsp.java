package org.apache.jsp.e_002dcommerce;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class AdminConfirm_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("\r\n");
      out.write("\r\n");
      out.write("<!DOCTYPE html>\r\n");
      out.write("<html>\r\n");
      out.write("<head>\r\n");
      out.write("<meta charset=\"UTF-8\">\r\n");
      out.write("<title>Admin Panel - Payment Approvals</title>\r\n");
      out.write("<style>\r\n");
      out.write("body { font-family:Poppins,sans-serif; background:#f3f4f6; text-align:center; padding:40px; }\r\n");
      out.write("table { border-collapse:collapse; width:80%; margin:auto; background:white; }\r\n");
      out.write("th, td { border:1px solid #ccc; padding:10px; text-align:center; }\r\n");
      out.write("th { background:#007bff; color:white; }\r\n");
      out.write("button { padding:6px 12px; border:none; border-radius:6px; cursor:pointer; }\r\n");
      out.write(".approve { background:#28a745; color:white; }\r\n");
      out.write(".approve:hover { background:#1e7e34; }\r\n");
      out.write("</style>\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("\r\n");
      out.write("<h2>💼 Admin - Customer Payment Requests</h2>\r\n");
      out.write("\r\n");
      out.write("<table>\r\n");
      out.write("<tr>\r\n");
      out.write("    <th>ID</th>\r\n");
      out.write("    <th>Customer Email</th>\r\n");
      out.write("    <th>Message</th>\r\n");
      out.write("    <th>Status</th>\r\n");
      out.write("    <th>Seller Status Update</th> <!-- NEW COLUMN -->\r\n");
      out.write("    <th>Action</th>\r\n");
      out.write("</tr>\r\n");
      out.write("\r\n");

try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
        "root", "root"
    );
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery("SELECT * FROM admin_confirmations ORDER BY id DESC");

    while(rs.next()) {

      out.write("\r\n");
      out.write("<tr>\r\n");
      out.write("    <td>");
      out.print( rs.getInt("id") );
      out.write("</td>\r\n");
      out.write("    <td>");
      out.print( rs.getString("customer_email") );
      out.write("</td>\r\n");
      out.write("    <td>");
      out.print( rs.getString("message") );
      out.write("</td>\r\n");
      out.write("    <td>");
      out.print( rs.getString("status") );
      out.write("</td>\r\n");
      out.write("\r\n");
      out.write("    <!-- NEW COLUMN DATA -->\r\n");
      out.write("    <td>");
      out.print( rs.getString("Seller_status_Update") );
      out.write("</td>\r\n");
      out.write("\r\n");
      out.write("    <td>\r\n");
      out.write("        ");
 if("Pending".equals(rs.getString("status"))) { 
      out.write("\r\n");
      out.write("            <form action=\"ApproveRequest.jsp\" method=\"post\">\r\n");
      out.write("                <input type=\"hidden\" name=\"id\" value=\"");
      out.print( rs.getInt("id") );
      out.write("\">\r\n");
      out.write("                <button class=\"approve\">Approve ✅</button>\r\n");
      out.write("            </form>\r\n");
      out.write("        ");
 } else { 
      out.write("\r\n");
      out.write("            Approved\r\n");
      out.write("        ");
 } 
      out.write("\r\n");
      out.write("    </td>\r\n");
      out.write("</tr>\r\n");

    }
    rs.close();
    st.close();
    con.close();
} catch(Exception e) {
    out.println("<tr><td colspan='6'>Error: "+e.getMessage()+"</td></tr>");
}

      out.write("\r\n");
      out.write("</table>\r\n");
      out.write("</body>\r\n");
      out.write("</html>\r\n");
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
