package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;
import Product.*;

public final class Order_005fChecking_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<meta charset=\"UTF-8\">\n");
      out.write("<title>🛒 Cart Summary</title>\n");
      out.write("<style>\n");
      out.write("    body {\n");
      out.write("        font-family: Poppins, sans-serif;\n");
      out.write("        background: linear-gradient(135deg, #f0f8ff, #ffffff);\n");
      out.write("        margin: 0;\n");
      out.write("        padding: 0;\n");
      out.write("    }\n");
      out.write("    h2 {\n");
      out.write("        text-align: center;\n");
      out.write("        margin: 20px 0;\n");
      out.write("        color: #007bff;\n");
      out.write("    }\n");
      out.write("    table {\n");
      out.write("        width: 85%;\n");
      out.write("        margin: 0 auto;\n");
      out.write("        border-collapse: collapse;\n");
      out.write("        background: white;\n");
      out.write("        box-shadow: 0 2px 10px rgba(0,0,0,0.1);\n");
      out.write("        border-radius: 12px;\n");
      out.write("        overflow: hidden;\n");
      out.write("    }\n");
      out.write("    th, td {\n");
      out.write("        padding: 12px;\n");
      out.write("        text-align: center;\n");
      out.write("        border-bottom: 1px solid #ddd;\n");
      out.write("    }\n");
      out.write("    th {\n");
      out.write("        background: #007bff;\n");
      out.write("        color: white;\n");
      out.write("        font-size: 16px;\n");
      out.write("    }\n");
      out.write("    img {\n");
      out.write("        width: 80px;\n");
      out.write("        height: 80px;\n");
      out.write("        object-fit: cover;\n");
      out.write("        border-radius: 8px;\n");
      out.write("    }\n");
      out.write("    .total-row {\n");
      out.write("        font-weight: bold;\n");
      out.write("        font-size: 1.2em;\n");
      out.write("        background-color: #f8f9fa;\n");
      out.write("    }\n");
      out.write("    .back-btn {\n");
      out.write("        display: block;\n");
      out.write("        margin: 25px auto;\n");
      out.write("        padding: 10px 20px;\n");
      out.write("        background-color: #007bff;\n");
      out.write("        color: white;\n");
      out.write("        border: none;\n");
      out.write("        border-radius: 8px;\n");
      out.write("        font-size: 16px;\n");
      out.write("        cursor: pointer;\n");
      out.write("    }\n");
      out.write("    .back-btn:hover {\n");
      out.write("        background-color: #0056b3;\n");
      out.write("    }\n");
      out.write("    .empty {\n");
      out.write("        text-align: center;\n");
      out.write("        font-size: 18px;\n");
      out.write("        color: gray;\n");
      out.write("        margin-top: 40px;\n");
      out.write("    }\n");
      out.write("</style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<h2>Your Selected Products</h2>\n");
      out.write("\n");

    session = request.getSession(false);
    if (session == null || session.getAttribute("Customer_name") == null) {
        response.sendRedirect("BuyerLog.jsp");
        return;
    }

    ArrayList orderList = (ArrayList) session.getAttribute("orderList");
    double grandTotal = 0.0;

    if (orderList == null || orderList.isEmpty()) {

      out.write("\n");
      out.write("        <p class=\"empty\">🛍️ Your cart is empty. <a href=\"Customer_interface.jsp\">Continue Shopping</a></p>\n");

    } else {
        boolean hasSelected = false;

      out.write("\n");
      out.write("<table>\n");
      out.write("    <tr>\n");
      out.write("        <th>Image</th>\n");
      out.write("        <th>Product Name</th>\n");
      out.write("        <th>Category</th>\n");
      out.write("        <th>Price</th>\n");
      out.write("        <th>Quantity</th>\n");
      out.write("        <th>Total</th>\n");
      out.write("    </tr>\n");
      out.write("\n");

        for (Object obj : orderList) {
            Product p = (Product) obj;
            if (p.getSelect()) {
                hasSelected = true;
                int qty = p.getQuantitySelected();
                double price = p.getPrice();
                double total = price * qty;
                grandTotal += total;
                String imgPath = p.getImagePath() + "/" + p.getImageName();

      out.write("\n");
      out.write("    <tr>\n");
      out.write("        <td><img src=\"");
      out.print( imgPath );
      out.write("\" alt=\"");
      out.print( p.getName() );
      out.write("\"></td>\n");
      out.write("        <td>");
      out.print( p.getName() );
      out.write("</td>\n");
      out.write("        <td>");
      out.print( p.getCategory() );
      out.write("</td>\n");
      out.write("        <td>₹");
      out.print( String.format("%.2f", price) );
      out.write("</td>\n");
      out.write("        <td>");
      out.print( qty );
      out.write("</td>\n");
      out.write("        <td>₹");
      out.print( String.format("%.2f", total) );
      out.write("</td>\n");
      out.write("    </tr>\n");

            }
        }

        if (hasSelected) {

      out.write("\n");
      out.write("    <tr class=\"total-row\">\n");
      out.write("        <td colspan=\"5\" style=\"text-align:right;\">Grand Total:</td>\n");
      out.write("        <td>₹");
      out.print( String.format("%.2f", grandTotal) );
      out.write("</td>\n");
      out.write("    </tr>\n");
      out.write("</table>\n");
      out.write("\n");

        } else {

      out.write("\n");
      out.write("    <p class=\"empty\">🛍️ You haven’t selected any products yet. <a href=\"Customer_interface.jsp\">Continue Shopping</a></p>\n");

        }
    }

      out.write("\n");
      out.write("\n");
      out.write("<button class=\"back-btn\" onclick=\"window.location.href='Customer_interface.jsp'\">← Continue Shopping</button>\n");
      out.write("<button class=\"back-btn\" onclick=\"window.location.href='Payment_Page.jsp'\"> Procced to Payment </button>\n");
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
