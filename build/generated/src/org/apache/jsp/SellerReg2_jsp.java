package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.*;

public final class SellerReg2_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write('\n');

   String s1=request.getParameter("Name");
   String s2=request.getParameter("CNo");
   String s3=request.getParameter("Password");
   String s4=request.getParameter("Email").replaceAll("@gmail.com","").trim();
  
   try
   {
       Class.forName("com.mysql.cj.jdbc.Driver");
       Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false","root","root");
       
       Statement st=con.createStatement();
       st.executeUpdate("insert into SRegister values('"+s1+"','"+s2+"','"+s3+"','"+s4+"')");
       out.print("Data Inserted");
       
       String Create_Database = "CREATE TABLE IF NOT EXISTS `" +"Seller_"+s4 + "` (" +
             "id INT AUTO_INCREMENT PRIMARY KEY, " +
             "Name VARCHAR(30), " +
             "Category VARCHAR(30), " +
             "Quantity INT, " +
             "Image_Name VARCHAR(30), " +
             "Image_Path VARCHAR(100), " +
             "Price INT, " +
             "Expiry DATE)";
       
       st.executeUpdate(Create_Database);

       response.sendRedirect("Sellerlog.jsp");
       con.close();
      
      
       
   }
   catch(SQLIntegrityConstraintViolationException e1)
   {
      out.print("Duplicate Email");
      request.setAttribute("error", "Duplicate Email!!!");
      request.setAttribute("Name",s1);
      request.setAttribute("CNo",s2); 
      request.setAttribute("Password",s3);
      request.setAttribute("Email",s4);
      
        RequestDispatcher rd = request.getRequestDispatcher("SRegister.jsp"); 
        rd.forward(request, response);
   }
   catch(Exception e)
   {
       out.print(e);
   }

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
