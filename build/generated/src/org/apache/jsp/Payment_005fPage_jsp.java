package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class Payment_005fPage_jsp extends org.apache.jasper.runtime.HttpJspBase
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

    // Get customer email from session
    session = request.getSession(false);
    if (session == null || session.getAttribute("Customer_name") == null) {
        response.sendRedirect("BuyerLog.jsp");
        return;
    }
    String email = (String) session.getAttribute("Customer_name"); // customer email

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("<meta charset=\"UTF-8\">\n");
      out.write("<title>Seller Payment</title>\n");
      out.write("<style>\n");
      out.write("body { font-family: Poppins,sans-serif; background:#f9fafc; text-align:center; padding:40px; }\n");
      out.write("#loading {\n");
      out.write("    display:none;\n");
      out.write("    position:fixed; top:0; left:0;\n");
      out.write("    width:100%; height:100%;\n");
      out.write("    background: rgba(255,255,255,0.9);\n");
      out.write("    text-align:center; padding-top:200px;\n");
      out.write("    font-size:24px; color:#007bff;\n");
      out.write("}\n");
      out.write("button { background:#007bff; color:white; border:none; padding:10px 20px; border-radius:6px; cursor:pointer; }\n");
      out.write("button:hover { background:#0056b3; }\n");
      out.write("input { width:200px; padding:10px; font-size:16px; border-radius:6px; border:1px solid #ccc; text-align:right; }\n");
      out.write("</style>\n");
      out.write("<script>\n");
      out.write("// Store JSP session email into JS variable\n");
      out.write("var customerEmail = \"");
      out.print( email );
      out.write("\";\n");
      out.write("\n");
      out.write("// Called when user clicks Send Payment Request\n");
      out.write("function startPayment() {\n");
      out.write("    const amount = document.getElementById('amount').value.trim();\n");
      out.write("\n");
      out.write("    // Validate number\n");
      out.write("    if(amount === \"\" || isNaN(amount) || Number(amount) <= 0) {\n");
      out.write("        alert(\"Please enter a valid number\");\n");
      out.write("        return;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    document.getElementById('loading').style.display = 'block';\n");
      out.write("\n");
      out.write("    // Send data to backend without reloading page\n");
      out.write("    fetch('SendRequest.jsp', {\n");
      out.write("        method: 'POST',\n");
      out.write("        headers: {'Content-Type':'application/x-www-form-urlencoded'},\n");
      out.write("        body: \"email=\" + encodeURIComponent(customerEmail) + \"&message=\" + encodeURIComponent(amount)\n");
      out.write("    })\n");
      out.write("    .then(res => res.text())\n");
      out.write("    .then(() => checkStatus()) // start checking approval\n");
      out.write("    .catch(err => {\n");
      out.write("        document.getElementById('loading').innerHTML = \"Error sending request!\";\n");
      out.write("        console.error(err);\n");
      out.write("    });\n");
      out.write("}\n");
      out.write("\n");
      out.write("// Check database every 3 seconds for status\n");
      out.write("function checkStatus() {\n");
      out.write("    fetch('CheckStatus.jsp')\n");
      out.write("    .then(res => res.text())\n");
      out.write("    .then(status => {\n");
      out.write("        if(status.trim() === 'Approved') {\n");
      out.write("            document.getElementById('loading').innerHTML = \"? Transaction Completed!\";\n");
      out.write("        } else if(status.trim() === 'Error') {\n");
      out.write("            document.getElementById('loading').innerHTML = \"? Error: Session expired!\";\n");
      out.write("        } else {\n");
      out.write("            setTimeout(checkStatus, 3000); // check again after 3s\n");
      out.write("        }\n");
      out.write("    })\n");
      out.write("    .catch(err => {\n");
      out.write("        document.getElementById('loading').innerHTML = \"Error checking status!\";\n");
      out.write("        console.error(err);\n");
      out.write("    });\n");
      out.write("}\n");
      out.write("</script>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<h2>? Seller Payment Portal</h2>\n");
      out.write("\n");
      out.write("<input type=\"number\" id=\"amount\" placeholder=\"Enter Amount\" min=\"1\" required>\n");
      out.write("<br><br>\n");
      out.write("<button onclick=\"startPayment()\">Send Payment Request</button>\n");
      out.write("\n");
      out.write("<div id=\"loading\">? Waiting for Admin Confirmation...</div>\n");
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
