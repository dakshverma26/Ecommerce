package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Log_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <meta charset=\"UTF-8\">\n");
      out.write("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("  <title>Future of Shopping - Diagonal Split</title>\n");
      out.write("  <link href=\"logc.css\" rel=\"stylesheet\">\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("  <div class=\"navbar\">\n");
      out.write("    <div class=\"menu\">\n");
      out.write("      <a href=\"Log.jsp\" class=\"active\">Home</a>\n");
      out.write("      <a href=\"Sellerlog.jsp\">Seller</a>\n");
      out.write("      <a href=\"BuyerLog.jsp\">Buyer</a>\n");
      out.write("      <a href=\"Adminlog.jsp\">Admin</a>\n");
      out.write("    </div>\n");
      out.write("  </div>\n");
      out.write("  <div class=\"hero-section\">\n");
      out.write("    <!-- ? Animated Text Section -->\n");
      out.write("    <div class=\"text-content\">\n");
      out.write("      <h1 class=\"animate-title\">Your Online Market</h1>\n");
      out.write("      <p class=\"animate-subtitle\">\n");
      out.write("        Shop millions of products from trusted sellers worldwide. Fast delivery, secure payments,\n");
      out.write("        and a seamless shopping experience?all in one place.\n");
      out.write("      </p>\n");
      out.write("    </div>\n");
      out.write("    <div class=\"image-split\"></div>\n");
      out.write("\n");
      out.write("  </div>\n");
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
