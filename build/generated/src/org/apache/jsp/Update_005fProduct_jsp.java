package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.io.*;
import java.sql.*;
import javax.servlet.http.*;
import javax.servlet.*;

public final class Update_005fProduct_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Product Inventory</title>\n");
      out.write("\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: 'Poppins', sans-serif;\n");
      out.write("            background: linear-gradient(135deg, #2193b0, #6dd5ed);\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            height: 100vh;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .container {\n");
      out.write("            width: 90%;\n");
      out.write("            max-width: 1000px;\n");
      out.write("            background: #fff;\n");
      out.write("            padding: 25px;\n");
      out.write("            border-radius: 15px;\n");
      out.write("            box-shadow: 0 8px 20px rgba(0,0,0,0.2);\n");
      out.write("            overflow-y: auto;\n");
      out.write("            max-height: 85vh;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #333;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-card {\n");
      out.write("            display: flex;\n");
      out.write("            align-items: center;\n");
      out.write("            justify-content: space-between;\n");
      out.write("            border: 1px solid #ddd;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            padding: 15px;\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("            background-color: #fafafa;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-card:hover {\n");
      out.write("            background-color: #eaf6ff;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-info {\n");
      out.write("            flex: 2;\n");
      out.write("            padding-left: 15px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-info h3 {\n");
      out.write("            margin: 5px 0;\n");
      out.write("            color: #222;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-info p {\n");
      out.write("            margin: 3px 0;\n");
      out.write("            color: #555;\n");
      out.write("            font-size: 14px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-img {\n");
      out.write("            flex: 1;\n");
      out.write("            text-align: center;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .product-img img {\n");
      out.write("            width: 120px;\n");
      out.write("            height: 120px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            object-fit: cover;\n");
      out.write("            border: 1px solid #ccc;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .scrollable {\n");
      out.write("            overflow-y: auto;\n");
      out.write("            max-height: 70vh;\n");
      out.write("            padding-right: 10px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .back-btn {\n");
      out.write("            display: block;\n");
      out.write("            margin: 20px auto 0;\n");
      out.write("            text-align: center;\n");
      out.write("            width: 150px;\n");
      out.write("            background-color: #2193b0;\n");
      out.write("            color: white;\n");
      out.write("            text-decoration: none;\n");
      out.write("            padding: 10px;\n");
      out.write("            border-radius: 10px;\n");
      out.write("            transition: 0.3s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .back-btn:hover {\n");
      out.write("            background-color: #6dd5ed;\n");
      out.write("            color: #000;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<div class=\"container\">\n");
      out.write("    <h2>Select the Product 🛒</h2>\n");
      out.write("\n");
      out.write("   <div class=\"scrollable\">\n");
      out.write("    ");

        session = request.getSession(false);
        if (session == null || session.getAttribute("Email") == null) {
            out.print("<h3 style='color:red;text-align:center;'>Session expired! Please log in again.</h3>");
            response.sendRedirect("Sellerlog.jsp");
            return;
        } 
        else
        {
            String seller = ((String) session.getAttribute("Email")).replaceAll("@gmail.com", "").toUpperCase().trim();
            String sellerSafe = seller.replaceAll("[^a-zA-Z0-9]", "_");

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false",
                    "root", "root"
                );

                String query = "SELECT id, Name, Category, Quantity, Image_Name, Image_Path, Price, Expiry FROM seller_" + sellerSafe;
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                boolean found = false;
                while (rs.next()) {
                    found = true;
                    int id = rs.getInt("id");
                    String name = rs.getString("Name");
                    String category = rs.getString("Category");
                    int quantity = rs.getInt("Quantity");
                    String imageName = rs.getString("Image_Name");
                    String imagePath = rs.getString("Image_Path");
                    int price = rs.getInt("Price");
                    String expiry = rs.getString("Expiry");

                    String fullPath = imagePath + "/" + imageName;
    
      out.write("\n");
      out.write("\n");
      out.write("    <form action=\"UpdateProductAction.jsp\" method=\"get\">\n");
      out.write("        <div class=\"product-card\">\n");
      out.write("            <div class=\"product-img\">\n");
      out.write("                <img src=\"");
      out.print( fullPath );
      out.write("\" alt=\"");
      out.print( name );
      out.write("\">\n");
      out.write("            </div>\n");
      out.write("            <div class=\"product-info\">\n");
      out.write("                <h3 name=\"name\">");
      out.print( name );
      out.write("</h3>\n");
      out.write("                <p name=\"id\"><strong>ID..:</strong> ");
      out.print( id );
      out.write("</p>\n");
      out.write("                <p name=\"category\"> <strong>Category:</strong> ");
      out.print( category );
      out.write("</p>\n");
      out.write("                <p name=\"quantity\"><strong>Quantity:</strong> ");
      out.print( quantity );
      out.write("</p>\n");
      out.write("                <p name=\"price\"><strong>Price:</strong> ₹");
      out.print( price );
      out.write("</p>\n");
      out.write("                <p name=\"expiry\"><strong>Expiry:</strong> ");
      out.print( expiry );
      out.write("</p>\n");
      out.write("               \n");
      out.write("                <button type=\"submit\" style=\"padding:8px 15px; border:none; background-color:#2193b0; color:white; border-radius:8px; cursor:pointer;\">\n");
      out.write("                    ✏️ Update\n");
      out.write("                </button>\n");
      out.write("            </div>\n");
      out.write("        </div>\n");
      out.write("    </form>\n");
      out.write("\n");
      out.write("    ");

                }
                if (!found) {
                    out.print("<h3 style='text-align:center;color:gray;'>No products found in your inventory.</h3>");
                }
                rs.close();
                ps.close();
                con.close();
            } catch (Exception e) {
                out.print("<h3 style='color:red;text-align:center;'>Error: " + e.getMessage() + "</h3>");
            }
        }
    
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
