package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;
import javax.servlet.http.*;
import Minor_Project.*;

public final class add_005fto_005fcart_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("application/json;charset=UTF-8");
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

    request.setCharacterEncoding("UTF-8");

    String name = request.getParameter("name");
    String imagePath = request.getParameter("imagePath");
    String priceStr = request.getParameter("price");
    String expiry = request.getParameter("expiry");
    String qtyStr = request.getParameter("quantity");

    int addQty = 1;
    if(qtyStr != null && !qtyStr.trim().isEmpty()) {
        try { addQty = Integer.parseInt(qtyStr); if(addQty < 1) addQty = 1; } catch(Exception ex){ addQty = 1; }
    }

    HttpSession sessionObj = request.getSession(true);
    List<Product> cart = (List<Product>) sessionObj.getAttribute("cart");
    if(cart == null) cart = new ArrayList<Product>();

    String xreq = request.getHeader("X-Requested-With");

    if(name != null && !name.trim().isEmpty() && priceStr != null && !priceStr.trim().isEmpty())
    {
        double price = 0;
        try{ price = Double.parseDouble(priceStr); } catch(Exception ex)
        {}
            
        boolean found = false;
        for(Product p : cart){
            if(p.getName().equalsIgnoreCase(name)){
                p.setQuantity(p.getQuantity() + addQty);
                found = true;
                break;
            }
        }

        if(!found){
            cart.add(new Product(name, imagePath, addQty, price, expiry));
        }

        sessionObj.setAttribute("cart", cart);

        int currentQty = 0;
        for(Product p : cart)
            if(p.getName().equalsIgnoreCase(name))
                currentQty = p.getQuantity();

        if("XMLHttpRequest".equals(xreq)){
            out.print("{\"status\":\"ok\",\"currentQuantity\":"+currentQty+"}");
        } else {
            response.sendRedirect("cart.jsp");
        }
    } else {
        if("XMLHttpRequest".equals(xreq)){
            out.print("{\"status\":\"error\",\"message\":\"Missing parameters: name or price\"}");
        } else {
            response.sendRedirect("Customer_interface.jsp");
        }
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
