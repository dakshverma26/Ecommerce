package org.apache.jsp.e_002dcommerce;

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

      out.write("<!DOCTYPE html>\r\n");
      out.write("<html lang=\"en\">\r\n");
      out.write("<head>\r\n");
      out.write("  <title>HOME PAGE</title>\r\n");
      out.write("  <link href=\"https://fonts.googleapis.com/css2?family=Inter:wght@400;600;800&display=swap\" rel=\"stylesheet\">\r\n");
      out.write("  <style>\r\n");
      out.write("    :root {\r\n");
      out.write("      --text: #ffffff;\r\n");
      out.write("      --btn-bg: rgba(255, 255, 255, 0.15);\r\n");
      out.write("      --btn-hover: rgba(255, 255, 255, 0.25);\r\n");
      out.write("      --shadow: 0 12px 30px rgba(0, 0, 0, 0.3);\r\n");
      out.write("      --radius: 14px;\r\n");
      out.write("    }\r\n");
      out.write("    * { box-sizing: border-box; margin: 0; padding: 0; }\r\n");
      out.write("    body {\r\n");
      out.write("      height: 100vh;\r\n");
      out.write("      display: flex;\r\n");
      out.write("      flex-direction: column;\r\n");
      out.write("      justify-content: center;\r\n");
      out.write("      align-items: center;\r\n");
      out.write("      font-family: 'Inter', system-ui, sans-serif;\r\n");
      out.write("      color: var(--text);\r\n");
      out.write("      overflow: hidden;\r\n");
      out.write("      background: linear-gradient(270deg, #667eea, #764ba2, #ff6a00, #ffcc00);\r\n");
      out.write("      background-size: 800% 800%;\r\n");
      out.write("      animation: gradientAnimation 20s ease infinite;\r\n");
      out.write("      position: relative;\r\n");
      out.write("    }\r\n");
      out.write("    /* Animated gradient */\r\n");
      out.write("    @keyframes gradientAnimation {\r\n");
      out.write("      0% { background-position: 0% 50%; }\r\n");
      out.write("      50% { background-position: 100% 50%; }\r\n");
      out.write("      100% { background-position: 0% 50%; }\r\n");
      out.write("    }\r\n");
      out.write("    h1 {\r\n");
      out.write("    font-size: 3.5rem;\r\n");
      out.write("    margin-bottom: 60px;\r\n");
      out.write("    text-align: center;\r\n");
      out.write("      text-shadow: 2px 2px 20px rgba(0,0,0,0.3);\r\n");
      out.write("      animation: fadeInDown 1s ease-out forwards;\r\n");
      out.write("      z-index: 2;\r\n");
      out.write("      position: relative;\r\n");
      out.write("    }\r\n");
      out.write("    .btn-container {\r\n");
      out.write("      display: flex;\r\n");
      out.write("      gap: 40px;\r\n");
      out.write("      flex-wrap: wrap;\r\n");
      out.write("      z-index: 2;\r\n");
      out.write("      position: relative;\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    .btn {\r\n");
      out.write("      padding: 18px 50px;\r\n");
      out.write("      font-size: 1.25rem;\r\n");
      out.write("      font-weight: 700;\r\n");
      out.write("      color: var(--text);\r\n");
      out.write("      background: var(--btn-bg);\r\n");
      out.write("      border: 2px solid rgba(255,255,255,0.3);\r\n");
      out.write("      border-radius: var(--radius);\r\n");
      out.write("      cursor: pointer;\r\n");
      out.write("      box-shadow: var(--shadow);\r\n");
      out.write("      text-decoration: none;\r\n");
      out.write("      text-align: center;\r\n");
      out.write("      transition: all 0.4s ease;\r\n");
      out.write("      backdrop-filter: blur(10px);\r\n");
      out.write("      animation: floatUp 1.5s ease-in-out infinite alternate, fadeIn 1s ease forwards;\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    .btn:hover {\r\n");
      out.write("      background: var(--btn-hover);\r\n");
      out.write("      transform: translateY(-6px) scale(1.1);\r\n");
      out.write("      box-shadow: 0 18px 45px rgba(0,0,0,0.4);\r\n");
      out.write("      border-color: rgba(255,255,255,0.5);\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    /* Button animations */\r\n");
      out.write("    @keyframes floatUp {\r\n");
      out.write("      0% { transform: translateY(0); }\r\n");
      out.write("      100% { transform: translateY(-10px); }\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    @keyframes fadeIn {\r\n");
      out.write("      0% { opacity: 0; transform: translateY(20px); }\r\n");
      out.write("      100% { opacity: 1; transform: translateY(0); }\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    @keyframes fadeInDown {\r\n");
      out.write("      0% { opacity: 0; transform: translateY(-50px); }\r\n");
      out.write("      100% { opacity: 1; transform: translateY(0); }\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    /* Particle container */\r\n");
      out.write("    .particles {\r\n");
      out.write("      position: absolute;\r\n");
      out.write("      width: 100%;\r\n");
      out.write("      height: 100%;\r\n");
      out.write("      overflow: hidden;\r\n");
      out.write("      top: 0;\r\n");
      out.write("      left: 0;\r\n");
      out.write("      z-index: 1;\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    .particle {\r\n");
      out.write("      position: absolute;\r\n");
      out.write("      background: rgba(255, 255, 255, 0.5);\r\n");
      out.write("      border-radius: 50%;\r\n");
      out.write("      opacity: 0.6;\r\n");
      out.write("      animation: floatParticle linear infinite;\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    @keyframes floatParticle {\r\n");
      out.write("      0% { transform: translateY(0) translateX(0); opacity: 0.5; }\r\n");
      out.write("      50% { opacity: 1; }\r\n");
      out.write("      100% { transform: translateY(-100vh) translateX(50px); opacity: 0; }\r\n");
      out.write("    }\r\n");
      out.write("    @media(max-width: 600px) {\r\n");
      out.write("      .btn-container { flex-direction: column; gap: 25px; }\r\n");
      out.write("      h1 { font-size: 2.5rem; margin-bottom: 40px; }\r\n");
      out.write("      .btn { width: 200px; padding: 15px; }\r\n");
      out.write("    }\r\n");
      out.write("  </style>\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("  <h1>Connect Buyers & Sellers Seamlessly</h1>\r\n");
      out.write("  <div class=\"btn-container\">\r\n");
      out.write("    <a href=\"BuyerLog.jsp\" class=\"btn\">BUYER</a>\r\n");
      out.write("    <a href=\"Sellerlog.jsp\" class=\"btn\">SELLER</a>\r\n");
      out.write("     <a href=\"Adminlog.jsp\" class=\"btn\">Admin</a>\r\n");
      out.write("  </div>\r\n");
      out.write("  <!-- Particle background -->\r\n");
      out.write("  <div class=\"particles\" id=\"particles\"></div>\r\n");
      out.write("\r\n");
      out.write("  <script>\r\n");
      out.write("    const particlesContainer = document.getElementById('particles');\r\n");
      out.write("    const particleCount = 50;\r\n");
      out.write("\r\n");
      out.write("    for(let i = 0; i < particleCount; i++){\r\n");
      out.write("      const particle = document.createElement('div');\r\n");
      out.write("      particle.classList.add('particle');\r\n");
      out.write("      const size = Math.random() * 6 + 4; // 4px - 10px\r\n");
      out.write("      particle.style.width = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${size}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("px`;\r\n");
      out.write("      particle.style.height = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${size}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("px`;\r\n");
      out.write("      particle.style.left = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${Math.random() * 100}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("%`;\r\n");
      out.write("      particle.style.animationDuration = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${Math.random() * 10 + 10}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("s`;\r\n");
      out.write("      particle.style.animationDelay = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${Math.random() * 10}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("s`;\r\n");
      out.write("      particlesContainer.appendChild(particle);\r\n");
      out.write("    }\r\n");
      out.write("  </script>\r\n");
      out.write("</body>\r\n");
      out.write("</html>\r\n");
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
