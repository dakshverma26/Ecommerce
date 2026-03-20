package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class BuyerLog_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("    <!doctype html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <title>Buyer Center ? Login/Register</title>\n");
      out.write("  <link href=\"buyerc.css\" rel=\"stylesheet\" />\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("  <div class=\"wrap\">\n");
      out.write("    <main class=\"card\" aria-labelledby=\"welcomeTitle\">\n");
      out.write("      <section class=\"left\">\n");
      out.write("        <div class=\"brand\" aria-label=\"Brand\">\n");
      out.write("          <div class=\"logo-text\">Thanks for Chossing our Platform</div>\n");
      out.write("          <span class=\"badge\">Happy Shopping</span>\n");
      out.write("        </div>\n");
      out.write("        <form action=\"BRegister.jsp\">\n");
      out.write("        <div class=\"tabs\">\n");
      out.write("          <div class=\"tab active\" data-tab=\"login\">Login</div>\n");
      out.write("          <a href=\"index.html\"></a>\n");
      out.write("          <button class=\"btn\" type=\"submit\" class=\"tab active\">Register</button>\n");
      out.write("          </div>\n");
      out.write("         </form>\n");
      out.write("        <form class=\"form\" id=\"loginForm\"  action=\"BuyerLog2.jsp\">\n");
      out.write("          <label class=\"input\">\n");
      out.write("            <svg class=\"icon\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><rect x=\"2\" y=\"4\" width=\"20\" height=\"16\" rx=\"3\"/><path d=\"M22 7L12 13 2 7\"/></svg>\n");
      out.write("            <input type=\"email\" placeholder=\"Your Email Address\" required aria-label=\"Email address\" name=\"Email\" />\n");
      out.write("            \n");
      out.write("          </label>\n");
      out.write("          <label class=\"input\">\n");
      out.write("            <svg class=\"icon\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><rect x=\"3\" y=\"11\" width=\"18\" height=\"11\" rx=\"2\"/><path d=\"M7 11V7a5 5 0 0 1 10 0v4\"/></svg>\n");
      out.write("            <input id=\"pwdLogin\" type=\"password\" placeholder=\"Password\"  name=\"Password\" required aria-label=\"Password\" />\n");
      out.write("            <button class=\"peek\" type=\"button\" onclick=\"togglePwd('pwdLogin', this)\"><svg width=\"20\" height=\"20\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><path d=\"M1 12s4-8 11-8 11 8 11 8-4 8-11 8S1 12 1 12z\"/><circle cx=\"12\" cy=\"12\" r=\"3\"/></svg></button>\n");
      out.write("          </label>\n");
      out.write("          <div class=\"actions\">\n");
      out.write("            <button class=\"btn\" type=\"submit\">Login</button>\n");
      out.write("          </div>\n");
      out.write("         <div class=\"actions\">\n");
      out.write("          <button class=\"btn\" type=\"button\" onclick=\"goBack()\">Back</button>\n");
      out.write("        </div>\n");
      out.write("          <div class=\"links\">\n");
      out.write("            <span><a href=\"#\">Forgot Password?</a></span>\n");
      out.write("          </div>\n");
      out.write("             </section>\n");
      out.write("        <aside class=\"right\" aria-hidden=\"true\">\n");
      out.write("        <div>\n");
      out.write("          <svg class=\"hero\" viewBox=\"0 0 540 380\" xmlns=\"http://www.w3.org/2000/svg\">\n");
      out.write("            <g>\n");
      out.write("              <rect x=\"90\" y=\"210\" rx=\"28\" ry=\"28\" width=\"360\" height=\"150\" fill=\"#1f2a37\"/>\n");
      out.write("              <rect x=\"110\" y=\"228\" rx=\"18\" ry=\"18\" width=\"320\" height=\"114\" fill=\"#0f172a\"/>\n");
      out.write("              <rect x=\"125\" y=\"245\" width=\"290\" height=\"15\" rx=\"6\" fill=\"#e5e7eb\"/>\n");
      out.write("              <rect x=\"125\" y=\"266\" width=\"220\" height=\"15\" rx=\"6\" fill=\"#cbd5e1\"/>\n");
      out.write("              <rect x=\"125\" y=\"287\" width=\"180\" height=\"15\" rx=\"6\" fill=\"#94a3b8\"/>\n");
      out.write("            </g>\n");
      out.write("          </svg>\n");
      out.write("          <div class=\"tagline\"><div class=\"big\">Grow your business<br/></div></div>\n");
      out.write("        </div>\n");
      out.write("      </aside>\n");
      out.write("        <script>\n");
      out.write("            function goBack()\n");
      out.write("            {\n");
      out.write("            window.location.href=\"Log.jsp\"; \n");
      out.write("            }\n");
      out.write("            function togglePwd(id, btn){\n");
      out.write("      const input = document.getElementById(id);\n");
      out.write("      input.type = input.type === 'password' ? 'text' : 'password';\n");
      out.write("            }\n");
      out.write("        </script>\n");
      out.write("</body>\n");
      out.write("</html>");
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
