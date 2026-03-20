package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.io.*;
import java.sql.*;

public final class Image_005fFetch2_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

 
    // Base folder inside web directory
    String BASE_UPLOAD_DIR = "Photos";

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

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Find Image in Folder</title>\n");
      out.write("</head>\n");
      out.write("<body align=\"center\">\n");
      out.write("    <h2>Find Image from Photos Folder</h2>\n");
      out.write("\n");
      out.write("```\n");
      out.write("<form method=\"get\" action=\"\">\n");
      out.write("    <input type=\"text\" name=\"Product_Name\" placeholder=\"Enter image name (e.g. agresh_samosa.jpg)\" required>\n");
      out.write("    <input type=\"text\" name=\"Seller_Name\" placeholder=\"Enter Seller Name (e.g. agresh)\" required>\n");
      out.write("    <input type=\"submit\" value=\"Find Image\">\n");
      out.write("</form>\n");
      out.write("<br>\n");
      out.write("```\n");
      out.write('\n');
      out.write('\n');

String s1 = request.getParameter("Product_Name");
String s2 = request.getParameter("Seller_Name");

if (s1 != null && s2 != null) {
    s1= s1.replaceAll(" ","").toUpperCase();
    s2=s2.replaceAll(" ","").toUpperCase();
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false",
            "root", "root"
        );

        Statement st = con.createStatement();
        String query = "SELECT * FROM images WHERE product_name='"+ s1 +"' AND path='"+BASE_UPLOAD_DIR+"/"+s2+"'  ";
        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            String imagePath = rs.getString("path")+"/" + rs.getString("name");
    

      out.write("\n");
      out.write("\n");
      out.write("            <h3>Image Found!</h3>\n");
      out.write("            <img src=\"");
      out.print( imagePath );
      out.write("\" width=\"300\" height=\"300\" alt=\"Image Preview\">\n");
      out.write("            <br><br>\n");
      out.write("            <a href=\"Image_Fetch2.jsp\">Go to Practice Page</a>\n");

        } 
        else
        {
            out.print("<h3 style='color:red;'>Data Not Found</h3>"+BASE_UPLOAD_DIR+"/"+s2);
            out.print(" "+s1);
        }
        con.close();
    } catch (Exception e) {
        out.print("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        e.printStackTrace();
    }
}
else
{
    out.print("HEllo");
}

      out.write("\n");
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
