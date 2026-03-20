package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import Product.OrderProcessor;

public final class updateSellerStatus_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("\n");
      out.write("\n");
      out.write("\n");

    // 1️⃣ Get parameters from admin panel
    String idStr = request.getParameter("id");
    String sellerStatusParam = request.getParameter("sellerStatus"); // "Approved" ya "Declined"

    if(idStr == null || sellerStatusParam == null){
        out.print("Error: Missing parameters");
        return;
    }

    int requestId = 0;
    try {
        requestId = Integer.parseInt(idStr);
    } catch(Exception e) {
        out.print("Error: Invalid request ID");
        return;
    }

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root","root"
        );

        // 2️⃣ Fetch current seller status and order data
        ps = con.prepareStatement("SELECT Seller_status_Update, order_data FROM admin_confirmations WHERE id=?");
        ps.setInt(1, requestId);
        rs = ps.executeQuery();

        String currentSellerStatus = "Pending";
        String orderData = null;
        if(rs.next()){
            currentSellerStatus = rs.getString("Seller_status_Update");
            orderData = rs.getString("order_data");
        }
        rs.close();
        ps.close();

        // 3️⃣ Check if admin chose Declined → directly update seller_status
        if(!sellerStatusParam.equals("Approved")) {
            ps = con.prepareStatement("UPDATE admin_confirmations SET Seller_status_Update='Declined' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();
            out.print("Seller status set to Declined manually.");
            return;
        }

        // 4️⃣ If admin chose Approve → process order via helper class
        String result = OrderProcessor.processOrder(orderData);

        if(result.equals("Success")){
            ps = con.prepareStatement("UPDATE admin_confirmations SET Seller_status_Update='Approved' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();
            out.print("Seller order processed successfully. Status set to Approved.");
        } else {
            ps = con.prepareStatement("UPDATE admin_confirmations SET Seller_status_Update='Error' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();
            out.print("Seller order processing failed: " + result);
        }

    } catch(Exception e){
        out.print("Exception in updateSellerStatus.jsp: " + e.getMessage());
    } finally {
        try{ if(rs != null) rs.close(); } catch(Exception ex){}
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
