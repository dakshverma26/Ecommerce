package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;
import Product.*;

public final class UpdateProduct_005fCustomer_jsp extends org.apache.jasper.runtime.HttpJspBase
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

String productName = request.getParameter("productName");
String tableName = request.getParameter("tableName");
int quantity = Integer.parseInt(request.getParameter("quantity"));
boolean select = Boolean.parseBoolean(request.getParameter("select"));

ArrayList orderList = (ArrayList) session.getAttribute("orderList");
if (orderList != null) {
    for (int i = 0; i < orderList.size(); i++) {
        Product p = (Product) orderList.get(i);
        if (p.getName().equals(productName) && p.getTableName().equals(tableName)) {
            p.setQuantitySelected(quantity);
            p.setSelect(select);

            // ✅ If quantity = 0, deselect it
            if (quantity == 0) {
                p.setSelect(false);
                p.setQuantitySelected(0);
            }

            orderList.set(i, p); // update session list
            break;
        }
    }
    session.setAttribute("orderList", orderList); // ✅ save back to session
}

out.print("Updated");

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
