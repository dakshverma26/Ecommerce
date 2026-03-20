package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import java.util.*;
import Product.*;

public final class Customer_005finterface_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("<title>Customer Shopping Interface</title>\n");

            session = request.getSession(false);
        if (session == null || session.getAttribute("Customer_name") == null) {
            response.sendRedirect("BuyerLog.jsp");
            return;
        }


      out.write("\n");
      out.write("\n");
      out.write("<style>\n");
      out.write("body {\n");
      out.write("    font-family: Poppins, sans-serif;\n");
      out.write("    background: linear-gradient(135deg, #f0f8ff, #ffffff);\n");
      out.write("    margin: 0;\n");
      out.write("    padding: 0;\n");
      out.write("}\n");
      out.write(".top-bar {\n");
      out.write("    display: flex;\n");
      out.write("    justify-content: space-between;\n");
      out.write("    align-items: center;\n");
      out.write("    background-color: #007bff;\n");
      out.write("    color: white;\n");
      out.write("    padding: 12px 20px;\n");
      out.write("}\n");
      out.write(".top-bar h1 {\n");
      out.write("    margin: 0;\n");
      out.write("    font-size: 22px;\n");
      out.write("}\n");
      out.write(".profile-btn {\n");
      out.write("    background-color: white;\n");
      out.write("    color: #007bff;\n");
      out.write("    border: none;\n");
      out.write("    padding: 8px 16px;\n");
      out.write("    border-radius: 6px;\n");
      out.write("    cursor: pointer;\n");
      out.write("}\n");
      out.write(".filter-bar {\n");
      out.write("    text-align: center;\n");
      out.write("    margin-top: 15px;\n");
      out.write("}\n");
      out.write(".filter-bar select {\n");
      out.write("    padding: 8px 12px;\n");
      out.write("    border-radius: 6px;\n");
      out.write("    border: 1px solid #007bff;\n");
      out.write("    font-size: 15px;\n");
      out.write("}\n");
      out.write(".container {\n");
      out.write("    display: grid;\n");
      out.write("    grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));\n");
      out.write("    gap: 20px;\n");
      out.write("    padding: 20px;\n");
      out.write("}\n");
      out.write(".card {\n");
      out.write("    background: #fff;\n");
      out.write("    border-radius: 12px;\n");
      out.write("    padding: 15px;\n");
      out.write("    text-align: center;\n");
      out.write("    box-shadow: 0 2px 6px rgba(0,0,0,0.1);\n");
      out.write("    position: relative;\n");
      out.write("}\n");
      out.write(".card img {\n");
      out.write("    width: 100%;\n");
      out.write("    height: 150px;\n");
      out.write("    object-fit: contain;\n");
      out.write("}\n");
      out.write("button {\n");
      out.write("    background-color: #007bff;\n");
      out.write("    color: white;\n");
      out.write("    border: none;\n");
      out.write("    padding: 8px 15px;\n");
      out.write("    border-radius: 6px;\n");
      out.write("    cursor: pointer;\n");
      out.write("}\n");
      out.write("button:hover {\n");
      out.write("    background-color: #0056b3;\n");
      out.write("}\n");
      out.write(".quantity-control {\n");
      out.write("    display: flex;\n");
      out.write("    justify-content: center;\n");
      out.write("    align-items: center;\n");
      out.write("    gap: 10px;\n");
      out.write("    margin-top: 10px;\n");
      out.write("}\n");
      out.write(".quantity-control button {\n");
      out.write("    background-color: #ddd;\n");
      out.write("    color: #333;\n");
      out.write("    border: none;\n");
      out.write("    width: 30px;\n");
      out.write("    height: 30px;\n");
      out.write("    border-radius: 4px;\n");
      out.write("    font-size: 18px;\n");
      out.write("}\n");
      out.write(".status {\n");
      out.write("    font-size: 14px;\n");
      out.write("    color: green;\n");
      out.write("    margin-top: 5px;\n");
      out.write("}\n");
      out.write("</style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<div class=\"top-bar\">\n");
      out.write("    <h1>🛍️ Customer Shopping Interface</h1>\n");
      out.write("    <button class=\"profile-btn\" onclick=\"window.location.href='Customer_Profile.jsp'\">Profile</button>\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("<div class=\"filter-bar\">\n");
      out.write("    <form method=\"get\" action=\"Customer_interface.jsp\">\n");
      out.write("        <label for=\"category\">Filter by Category: </label>\n");
      out.write("        <select name=\"category\" id=\"category\" onchange=\"this.form.submit()\">\n");
      out.write("            <option value=\"All\">All</option>\n");
      out.write("            <option value=\"Dairy Products\" ");
      out.print( "Dairy".equals(request.getParameter("category")) ? "selected" : "" );
      out.write(">Dairy</option>\n");
      out.write("            <option value=\"Daily\" ");
      out.print( "Daily".equals(request.getParameter("category")) ? "selected" : "" );
      out.write(">Daily</option>\n");
      out.write("            <option value=\"Cosmetic\" ");
      out.print( "Cosmetic".equals(request.getParameter("category")) ? "selected" : "" );
      out.write(">Cosmetic</option>\n");
      out.write("            <option value=\"Grocery\" ");
      out.print( "Grocery".equals(request.getParameter("category")) ? "selected" : "" );
      out.write(">Grocery</option>\n");
      out.write("        </select>\n");
      out.write("    </form>\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("<!-- ✅ Product Display -->\n");
      out.write("<div class=\"container\">\n");

    
    ArrayList orderList = (ArrayList) session.getAttribute("orderList");
    if (orderList == null) {
        orderList = new ArrayList();
        session.setAttribute("orderList", orderList);
    }

    String selectedCategory = request.getParameter("category");
    if (selectedCategory == null || "All".equals(selectedCategory)) {
        selectedCategory = "All";
    }

    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false",
        "root", "root"
    );

    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery("SELECT Email_id FROM sregister");
    
    int id = 0;
    while (rs.next()) {
        String sellerName = rs.getString("Email_id");
        String tableName = "seller_" + sellerName;

        try {
            String query = "SELECT Name, Category, Quantity, Image_Name, Image_Path, Price, Expiry FROM `" + tableName + "`";
            if (!"All".equals(selectedCategory)) {
                query += " WHERE Category = ?";
            }

            PreparedStatement ps = con.prepareStatement(query);
            if (!"All".equals(selectedCategory)) {
                ps.setString(1, selectedCategory);
            }

            ResultSet rs2 = ps.executeQuery();

            while (rs2.next()) {
                String name = rs2.getString("Name");
                String category = rs2.getString("Category");
                int quantity = rs2.getInt("Quantity");
                String imageName = rs2.getString("Image_Name");
                String imagePath = rs2.getString("Image_Path");
                int price = rs2.getInt("Price");
                String expiry = rs2.getString("Expiry");
                String fullPath = imagePath + "/" + imageName;

                Product existing = null;
                for (int i = 0; i < orderList.size(); i++) {
                    Product p = (Product) orderList.get(i);
                    if (p.getName().equals(name) && p.getTableName().equals(tableName)) {
                        existing = p;
                        break;
                    }
                }

                if (existing == null) {
                    Product article = new Product(id++,tableName, name, category, quantity, imageName, imagePath, price, expiry);
                    article.setSelect(false);
                    article.setQuantitySelected(0);
                    orderList.add(article);
                    existing = article;
                }

                boolean selected = existing.getSelect();
                int selectedQty = existing.getQuantitySelected();
                boolean showAddButton = !selected || selectedQty <= 0;

      out.write("\n");
      out.write("                <div class=\"card\" data-name=\"");
      out.print( name );
      out.write("\" data-table=\"");
      out.print( tableName );
      out.write("\">\n");
      out.write("                    <img src=\"");
      out.print( fullPath );
      out.write("\" alt=\"");
      out.print( name );
      out.write("\">\n");
      out.write("                    <h3>");
      out.print( name );
      out.write("</h3>\n");
      out.write("                    <p>Category: ");
      out.print( category );
      out.write("</p>\n");
      out.write("                    <p>Price: ₹");
      out.print( price );
      out.write("</p>\n");
      out.write("                    <p>Expiry: ");
      out.print( expiry );
      out.write("</p>\n");
      out.write("                    <p>Selected: ");
      out.print( existing.getSelect() );
      out.write("</p>\n");
      out.write("\n");
      out.write("                    ");
 if (showAddButton) { 
      out.write("\n");
      out.write("                        <button class=\"addBtn\" onclick=\"addToCart(this)\">Add to Cart</button>\n");
      out.write("                        <div class=\"quantity-control\" style=\"display:none;\">\n");
      out.write("                            <button onclick=\"changeQty(this, -1)\">−</button>\n");
      out.write("                            <span>1</span>\n");
      out.write("                            <button onclick=\"changeQty(this, 1)\">+</button>\n");
      out.write("                        </div>\n");
      out.write("                        <div class=\"status\"></div>\n");
      out.write("                    ");
 } else { 
      out.write("\n");
      out.write("                        <button class=\"addBtn\" onclick=\"addToCart(this)\" style=\"display:none;\">Add to Cart</button>\n");
      out.write("                        <div class=\"quantity-control\">\n");
      out.write("                            <button onclick=\"changeQty(this, -1)\">−</button>\n");
      out.write("                            <span>");
      out.print( selectedQty );
      out.write("</span>\n");
      out.write("                            <button onclick=\"changeQty(this, 1)\">+</button>\n");
      out.write("                        </div>\n");
      out.write("                        <div class=\"status\">Quantity = ");
      out.print( selectedQty );
      out.write("</div>\n");
      out.write("                    ");
 } 
      out.write("\n");
      out.write("                </div>\n");

            }
        } catch (Exception e) {
            out.println("<div>Error loading seller data: " + e.getMessage() + "</div>");
        }
    }
    con.close();

      out.write("\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("<div style=\"text-align:center; margin:20px;\">\n");
      out.write("    <button onclick=\"window.location.href='cart.jsp'\">🛒 See Your Cart</button>\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("<script>\n");
      out.write("function addToCart(btn) {\n");
      out.write("    const card = btn.closest(\".card\");\n");
      out.write("    const name = card.dataset.name;\n");
      out.write("    const table = card.dataset.table;\n");
      out.write("    const qtyDiv = card.querySelector(\".quantity-control\");\n");
      out.write("    const status = card.querySelector(\".status\");\n");
      out.write("\n");
      out.write("    btn.style.display = \"none\";\n");
      out.write("    qtyDiv.style.display = \"flex\";\n");
      out.write("    status.textContent = \"Quantity = 1\";\n");
      out.write("    qtyDiv.querySelector(\"span\").innerText = \"1\";\n");
      out.write("\n");
      out.write("    updateServer(name, table, 1, true);\n");
      out.write("}\n");
      out.write("\n");
      out.write("function changeQty(btn, delta) {\n");
      out.write("    const card = btn.closest(\".card\");\n");
      out.write("    const span = card.querySelector(\".quantity-control span\");\n");
      out.write("    let qty = parseInt(span.innerText) + delta;\n");
      out.write("    if (qty < 0) qty = 0;\n");
      out.write("    span.innerText = qty;\n");
      out.write("\n");
      out.write("    const name = card.dataset.name;\n");
      out.write("    const table = card.dataset.table;\n");
      out.write("    const status = card.querySelector(\".status\");\n");
      out.write("    const addBtn = card.querySelector(\".addBtn\");\n");
      out.write("\n");
      out.write("    if (qty <= 0) {\n");
      out.write("        card.querySelector(\".quantity-control\").style.display = \"none\";\n");
      out.write("        addBtn.style.display = \"inline-block\";\n");
      out.write("        status.textContent = \"Removed from cart\";\n");
      out.write("        updateServer(name, table, 0, false);\n");
      out.write("    } else {\n");
      out.write("        addBtn.style.display = \"none\";\n");
      out.write("        card.querySelector(\".quantity-control\").style.display = \"flex\";\n");
      out.write("        status.textContent = \"Quantity = \" + qty;\n");
      out.write("        updateServer(name, table, qty, true);\n");
      out.write("    }\n");
      out.write("}\n");
      out.write("\n");
      out.write("function updateServer(name, table, qty, select) {\n");
      out.write("    const xhr = new XMLHttpRequest();\n");
      out.write("    xhr.open(\"POST\", \"UpdateProduct_Customer.jsp\", true);\n");
      out.write("    xhr.setRequestHeader(\"Content-Type\", \"application/x-www-form-urlencoded\");\n");
      out.write("    xhr.send(\n");
      out.write("        \"productName=\" + encodeURIComponent(name) +\n");
      out.write("        \"&tableName=\" + encodeURIComponent(table) +\n");
      out.write("        \"&quantity=\" + qty +\n");
      out.write("        \"&select=\" + select\n");
      out.write("    );\n");
      out.write("}\n");
      out.write("</script>\n");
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
