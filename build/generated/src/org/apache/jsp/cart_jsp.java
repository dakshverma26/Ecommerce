package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;
import Product.*;

public final class cart_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write('\n');
      out.write('\n');

    // Session check
    session = request.getSession(false);
    if (session == null || session.getAttribute("Customer_name") == null) {
        response.sendRedirect("BuyerLog.jsp");
        return;
    }

    ArrayList<Product> orderList = (ArrayList<Product>) session.getAttribute("orderList");

    // --- Handle remove/deselect action via AJAX ---
    String removeIdStr = request.getParameter("removeId");
    if(removeIdStr != null) {
        int removeId = Integer.parseInt(removeIdStr);
        if(orderList != null) {
            for(Product p : orderList) {
                if(p.getProductId() == removeId) {
                    p.setSelect(false);
                    p.setQuantitySelected(0);
                    break;
                }
            }
            session.setAttribute("orderList", orderList);
        }
        out.print("success");
        return; // Important: Stop page rendering when called via AJAX
    }

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("<meta charset=\"UTF-8\">\n");
      out.write("<title>Your Cart</title>\n");
      out.write("<style>\n");
      out.write("body { font-family:Poppins,sans-serif; background:#e0f7fa; padding:20px; margin:0;}\n");
      out.write("h2 { text-align:center; margin-bottom:30px; }\n");
      out.write(".card { background:#fff; border-radius:12px; padding:15px; margin:15px auto; width:320px; box-shadow:0 4px 12px rgba(0,0,0,0.1); text-align:center; position:relative; }\n");
      out.write(".card img { width:150px; height:150px; object-fit:contain; border-radius:8px; }\n");
      out.write(".remove-btn { position:absolute; top:10px; right:10px; background:red; color:white; border:none; border-radius:6px; padding:5px 10px; cursor:pointer; }\n");
      out.write(".remove-btn:hover { background:#b71c1c; }\n");
      out.write("button { background:#007bff; color:white; border:none; padding:10px 20px; border-radius:6px; cursor:pointer; margin-top:15px; }\n");
      out.write("button:hover { background:#0056b3; }\n");
      out.write(".total-amount { font-weight:bold; font-size:18px; margin-top:20px; color:#0d47a1; text-align:center; }\n");
      out.write(".empty-msg { text-align:center; font-size:18px; color:#555; margin-top:50px; }\n");
      out.write("</style>\n");
      out.write("<script>\n");
      out.write("// Remove product via AJAX\n");
      out.write("function removeProduct(productId) {\n");
      out.write("    fetch('Cart.jsp?removeId=' + productId)\n");
      out.write("    .then(response => response.text())\n");
      out.write("    .then(data => {\n");
      out.write("        if(data.trim() === \"success\") {\n");
      out.write("            // Remove the card from DOM\n");
      out.write("            const card = document.getElementById('product-' + productId);\n");
      out.write("            if(card) card.remove();\n");
      out.write("\n");
      out.write("            // Recalculate total\n");
      out.write("            recalcTotal();\n");
      out.write("        }\n");
      out.write("    });\n");
      out.write("}\n");
      out.write("\n");
      out.write("// Recalculate total cart amount\n");
      out.write("function recalcTotal() {\n");
      out.write("    let total = 0;\n");
      out.write("    const cards = document.querySelectorAll('.card');\n");
      out.write("    cards.forEach(card => {\n");
      out.write("        const price = parseInt(card.getAttribute('data-price'));\n");
      out.write("        const qty = parseInt(card.getAttribute('data-qty'));\n");
      out.write("        total += price * qty;\n");
      out.write("    });\n");
      out.write("\n");
      out.write("    const totalElem = document.getElementById('total-amount');\n");
      out.write("    if(totalElem) totalElem.innerText = \"Total Cart Amount: ₹\" + total;\n");
      out.write("\n");
      out.write("    // If no cards left, show empty message\n");
      out.write("    if(cards.length === 0) {\n");
      out.write("        const emptyDiv = document.createElement('div');\n");
      out.write("        emptyDiv.className = 'empty-msg';\n");
      out.write("        emptyDiv.innerText = \"🛍️ Your cart is empty!\";\n");
      out.write("        document.body.appendChild(emptyDiv);\n");
      out.write("        if(totalElem) totalElem.remove();\n");
      out.write("    }\n");
      out.write("}\n");
      out.write("</script>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<h2>🛒 Your Cart</h2>\n");
      out.write("\n");

boolean hasItems = false;
if(orderList != null) {
    for(Product p : orderList) {
        if(p.getSelect() && p.getQuantitySelected() > 0) {
            hasItems = true;

      out.write("\n");
      out.write("\n");
      out.write(" <div class=\"card\" id=\"product-");
      out.print( p.getProductId() );
      out.write("\" data-price=\"");
      out.print( Integer.toString(p.getPrice()) );
      out.write("\" data-qty=\"");
      out.print( Integer.toString(p.getQuantitySelected()) );
      out.write("\">\n");
      out.write("\n");
      out.write("    <img src=\"");
      out.print( p.getImagePath() + "/" + p.getImageName() );
      out.write("\" alt=\"");
      out.print( p.getName() );
      out.write("\">\n");
      out.write("    <h3>");
      out.print( p.getName() );
      out.write("</h3>\n");
      out.write("    <p>Category: ");
      out.print( p.getCategory() );
      out.write("</p>\n");
      out.write("    <p>Quantity: ");
      out.print( p.getQuantitySelected() );
      out.write("</p>\n");
      out.write("    <p>Price per item: ₹");
      out.print( p.getPrice() );
      out.write("</p>\n");
      out.write("    <p><b>Total: ₹");
      out.print( p.getPrice() * p.getQuantitySelected() );
      out.write("</b></p>\n");
      out.write("    <p>Expiry: ");
      out.print( p.getExpiry() );
      out.write("</p>\n");
      out.write("\n");
      out.write("    <button class=\"remove-btn\" onclick=\"removeProduct(");
      out.print(p.getProductId());
      out.write(")\">✖ Remove</button>\n");
      out.write("</div>\n");

        }
    }
}

      out.write('\n');
      out.write('\n');

if(hasItems) {

      out.write("\n");
      out.write("<div class=\"total-amount\" id=\"total-amount\">Total Cart Amount: ₹");

    int totalAmount = 0;
    for(Product p : orderList) {
        if(p.getSelect() && p.getQuantitySelected() > 0)
            totalAmount += p.getPrice() * p.getQuantitySelected();
    }
    out.print(totalAmount);

      out.write("</div>\n");
      out.write("\n");
      out.write("<div style=\"text-align:center; margin-top:20px;\">\n");
      out.write("    <form action=\"Payment_Page.jsp\" method=\"get\">\n");
      out.write("        <button type=\"submit\">💳 Proceed to Payment</button>\n");
      out.write("    </form>\n");
      out.write("</div>\n");

} else {

      out.write("\n");
      out.write("<div class=\"empty-msg\">🛍️ Your cart is empty!</div>\n");

}

      out.write("\n");
      out.write("\n");
      out.write("<div style=\"text-align:center; margin-top:20px;\">\n");
      out.write("    <button onclick=\"window.location.href='Customer_interface.jsp'\">← Continue Shopping</button>\n");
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
