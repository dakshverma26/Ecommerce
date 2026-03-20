package org.apache.jsp;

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
      out.write("<title>Admin Confirmation Panel</title>\r\n");
      out.write("<style>\r\n");
      out.write("body { font-family: Poppins, sans-serif; padding:20px; background:#f7fbff; }\r\n");
      out.write("h2 { color:#0d47a1; text-align:center; }\r\n");
      out.write("table { width:100%; border-collapse:collapse; margin-top:15px; background:white; box-shadow:0 2px 8px rgba(0,0,0,0.05); }\r\n");
      out.write("th, td { padding:10px; border:1px solid #e0e0e0; text-align:left; }\r\n");
      out.write("th { background:#1976d2; color:white; }\r\n");
      out.write("form { margin:0; }\r\n");
      out.write("button { padding:6px 10px; }\r\n");
      out.write("</style>\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("<h2>Admin Confirmation Panel</h2>\r\n");
      out.write("\r\n");
      out.write("<table>\r\n");
      out.write("<tr>\r\n");
      out.write("    <th>ID</th>\r\n");
      out.write("    <th>Email</th>\r\n");
      out.write("    <th>Message</th>\r\n");
      out.write("    <th>Order Data</th>\r\n");
      out.write("    <th>Admin Status</th>\r\n");
      out.write("    <th>Seller Update Status</th>\r\n");
      out.write("    <th>Created At</th>\r\n");
      out.write("</tr>\r\n");
      out.write("\r\n");

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root","root"
        );

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM admin_confirmations ORDER BY id DESC");

        while(rs.next()) {
            int id = rs.getInt("id");
            String custEmail = rs.getString("customer_email");
            String message = rs.getString("message");
            String orderData = rs.getString("order_data");
            String adminStatus = rs.getString("status");
            String sellerStatus = rs.getString("Seller_status_Update");
            String createdAt = rs.getString("created_at");

      out.write("\r\n");
      out.write("\r\n");
      out.write("<tr>\r\n");
      out.write("    <td>");
      out.print( id );
      out.write("</td>\r\n");
      out.write("    <td>");
      out.print( custEmail != null ? custEmail : "-" );
      out.write("</td>\r\n");
      out.write("    <td>");
      out.print( message != null ? message : "-" );
      out.write("</td>\r\n");
      out.write("    <td style=\"max-width:300px; word-break:break-all;\">");
      out.print( orderData != null ? orderData : "-" );
      out.write("</td>\r\n");
      out.write("\r\n");
      out.write("    <!-- ADMIN STATUS COLUMN -->\r\n");
      out.write("    <td>\r\n");
      out.write("        ");

            if(adminStatus == null) adminStatus = "Pending";
            if("Pending".equalsIgnoreCase(adminStatus)) {
        
      out.write("\r\n");
      out.write("            <form action=\"updateAdminStatus.jsp\" method=\"post\">\r\n");
      out.write("                <input type=\"hidden\" name=\"id\" value=\"");
      out.print( id );
      out.write("\">\r\n");
      out.write("                <select name=\"adminStatus\">\r\n");
      out.write("                    <option value=\"Approved\">Approve</option>\r\n");
      out.write("                    <option value=\"Declined\">Decline</option>\r\n");
      out.write("                </select>\r\n");
      out.write("                <button type=\"submit\">Update</button>\r\n");
      out.write("            </form>\r\n");
      out.write("        ");

            } else if("Approved".equalsIgnoreCase(adminStatus)) {
        
      out.write("\r\n");
      out.write("            ✔ Approved\r\n");
      out.write("        ");

            } else {
        
      out.write("\r\n");
      out.write("            ❌ Declined\r\n");
      out.write("        ");

            }
        
      out.write("\r\n");
      out.write("    </td>\r\n");
      out.write("\r\n");
      out.write("    <!-- SELLER STATUS COLUMN -->\r\n");
      out.write("    <td>\r\n");
      out.write("        ");

            // If admin is Pending => show seller dropdown (both options)
            if("Pending".equalsIgnoreCase(adminStatus)) {
                // allow seller update while admin hasn't acted yet
        
      out.write("\r\n");
      out.write("            <form action=\"updateSellerStatus.jsp\" method=\"post\">\r\n");
      out.write("                <input type=\"hidden\" name=\"id\" value=\"");
      out.print( id );
      out.write("\">\r\n");
      out.write("                <select name=\"sellerStatus\">\r\n");
      out.write("                    <option value=\"Not Updated\" ");
      out.print( ("Not Updated".equalsIgnoreCase(sellerStatus) ? "selected" : "") );
      out.write(">Not Updated</option>\r\n");
      out.write("                    <option value=\"Approved\">Approve</option>\r\n");
      out.write("                    <option value=\"Declined\">Decline</option>\r\n");
      out.write("                </select>\r\n");
      out.write("                <button type=\"submit\">Update</button>\r\n");
      out.write("            </form>\r\n");
      out.write("        ");

            } else {
                // admin already decided → seller update disabled and show message
                // Show final sellerStatus if it's Approved/Declined, otherwise show "Status Updated"
                if(sellerStatus == null || "Not Updated".equalsIgnoreCase(sellerStatus)) {
        
      out.write("\r\n");
      out.write("                    <span style=\"color:gray;\">Status Updated</span>\r\n");
      out.write("        ");

                } else if("Approved".equalsIgnoreCase(sellerStatus)) {
        
      out.write("\r\n");
      out.write("                    ✔ Approved\r\n");
      out.write("        ");

                } else if("Declined".equalsIgnoreCase(sellerStatus)) {
        
      out.write("\r\n");
      out.write("                    ❌ Declined\r\n");
      out.write("        ");

                } else {
        
      out.write("\r\n");
      out.write("                    ");
      out.print( sellerStatus );
      out.write("\r\n");
      out.write("        ");

                }
            }
        
      out.write("\r\n");
      out.write("    </td>\r\n");
      out.write("\r\n");
      out.write("    <td>");
      out.print( createdAt != null ? createdAt : "-" );
      out.write("</td>\r\n");
      out.write("</tr>\r\n");
      out.write("\r\n");

        } // while
        rs.close();
        st.close();
        con.close();
    } catch(Exception e) {

      out.write("\r\n");
      out.write("<tr><td colspan=\"7\" style=\"color:red;\">Error: ");
      out.print( e.getMessage() );
      out.write("</td></tr>\r\n");

    }

      out.write("\r\n");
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
