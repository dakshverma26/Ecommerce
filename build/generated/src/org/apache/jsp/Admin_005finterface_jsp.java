package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Admin_005finterface_jsp extends org.apache.jasper.runtime.HttpJspBase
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

            session = request.getSession(false);
        if (session == null || session.getAttribute("Admin_name") == null) {
            response.sendRedirect("Adminlog.jsp");
            return;
        }


      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <title>HOME PAGE</title>\n");
      out.write("  <link href=\"https://fonts.googleapis.com/css2?family=Inter:wght@400;600;800&display=swap\" rel=\"stylesheet\">\n");
      out.write("  <style>\n");
      out.write("    :root {\n");
      out.write("      --text: #ffffff;\n");
      out.write("      --btn-bg: rgba(255, 255, 255, 0.15);\n");
      out.write("      --btn-hover: rgba(255, 255, 255, 0.25);\n");
      out.write("      --shadow: 0 12px 30px rgba(0, 0, 0, 0.3);\n");
      out.write("      --radius: 14px;\n");
      out.write("    }\n");
      out.write("    * { box-sizing: border-box; margin: 0; padding: 0; }\n");
      out.write("    body {\n");
      out.write("      height: 100vh;\n");
      out.write("      display: flex;\n");
      out.write("      flex-direction: column;\n");
      out.write("      justify-content: center;\n");
      out.write("      align-items: center;\n");
      out.write("      font-family: 'Inter', system-ui, sans-serif;\n");
      out.write("      color: var(--text);\n");
      out.write("      overflow: hidden;\n");
      out.write("      background: linear-gradient(270deg, #667eea, #764ba2, #ff6a00, #ffcc00);\n");
      out.write("      background-size: 800% 800%;\n");
      out.write("      animation: gradientAnimation 20s ease infinite;\n");
      out.write("      position: relative;\n");
      out.write("    }\n");
      out.write("    /* Animated gradient */\n");
      out.write("    @keyframes gradientAnimation {\n");
      out.write("      0% { background-position: 0% 50%; }\n");
      out.write("      50% { background-position: 100% 50%; }\n");
      out.write("      100% { background-position: 0% 50%; }\n");
      out.write("    }\n");
      out.write("    h1 {\n");
      out.write("    font-size: 3.5rem;\n");
      out.write("    margin-bottom: 60px;\n");
      out.write("    text-align: center;\n");
      out.write("      text-shadow: 2px 2px 20px rgba(0,0,0,0.3);\n");
      out.write("      animation: fadeInDown 1s ease-out forwards;\n");
      out.write("      z-index: 2;\n");
      out.write("      position: relative;\n");
      out.write("    }\n");
      out.write("    .btn-container {\n");
      out.write("      display: flex;\n");
      out.write("      gap: 40px;\n");
      out.write("      flex-wrap: wrap;\n");
      out.write("      z-index: 2;\n");
      out.write("      position: relative;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .btn {\n");
      out.write("      padding: 18px 50px;\n");
      out.write("      font-size: 1.25rem;\n");
      out.write("      font-weight: 700;\n");
      out.write("      color: var(--text);\n");
      out.write("      background: var(--btn-bg);\n");
      out.write("      border: 2px solid rgba(255,255,255,0.3);\n");
      out.write("      border-radius: var(--radius);\n");
      out.write("      cursor: pointer;\n");
      out.write("      box-shadow: var(--shadow);\n");
      out.write("      text-decoration: none;\n");
      out.write("      text-align: center;\n");
      out.write("      transition: all 0.4s ease;\n");
      out.write("      backdrop-filter: blur(10px);\n");
      out.write("      animation: floatUp 1.5s ease-in-out infinite alternate, fadeIn 1s ease forwards;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .btn:hover {\n");
      out.write("      background: var(--btn-hover);\n");
      out.write("      transform: translateY(-6px) scale(1.1);\n");
      out.write("      box-shadow: 0 18px 45px rgba(0,0,0,0.4);\n");
      out.write("      border-color: rgba(255,255,255,0.5);\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    /* Button animations */\n");
      out.write("    @keyframes floatUp {\n");
      out.write("      0% { transform: translateY(0); }\n");
      out.write("      100% { transform: translateY(-10px); }\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    @keyframes fadeIn {\n");
      out.write("      0% { opacity: 0; transform: translateY(20px); }\n");
      out.write("      100% { opacity: 1; transform: translateY(0); }\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    @keyframes fadeInDown {\n");
      out.write("      0% { opacity: 0; transform: translateY(-50px); }\n");
      out.write("      100% { opacity: 1; transform: translateY(0); }\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    /* Particle container */\n");
      out.write("    .particles {\n");
      out.write("      position: absolute;\n");
      out.write("      width: 100%;\n");
      out.write("      height: 100%;\n");
      out.write("      overflow: hidden;\n");
      out.write("      top: 0;\n");
      out.write("      left: 0;\n");
      out.write("      z-index: 1;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .particle {\n");
      out.write("      position: absolute;\n");
      out.write("      background: rgba(255, 255, 255, 0.5);\n");
      out.write("      border-radius: 50%;\n");
      out.write("      opacity: 0.6;\n");
      out.write("      animation: floatParticle linear infinite;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    @keyframes floatParticle {\n");
      out.write("      0% { transform: translateY(0) translateX(0); opacity: 0.5; }\n");
      out.write("      50% { opacity: 1; }\n");
      out.write("      100% { transform: translateY(-100vh) translateX(50px); opacity: 0; }\n");
      out.write("    }\n");
      out.write("    @media(max-width: 600px) {\n");
      out.write("      .btn-container { flex-direction: column; gap: 25px; }\n");
      out.write("      h1 { font-size: 2.5rem; margin-bottom: 40px; }\n");
      out.write("      .btn { width: 200px; padding: 15px; }\n");
      out.write("    }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("  <h1>Connect Buyers & Sellers Seamlessly</h1>\n");
      out.write("  <div class=\"btn-container\">\n");
      out.write("    <a href=\"Seller_Info.jsp\" class=\"btn\">Seller_Info</a>\n");
      out.write("    <a href=\"Customer_Info.jsp\" class=\"btn\">Customer_Info</a>\n");
      out.write("     \n");
      out.write("  </div>\n");
      out.write("  <!-- Particle background -->\n");
      out.write("  <div class=\"particles\" id=\"particles\"></div>\n");
      out.write("\n");
      out.write("  <script>\n");
      out.write("    const particlesContainer = document.getElementById('particles');\n");
      out.write("    const particleCount = 50;\n");
      out.write("\n");
      out.write("    for(let i = 0; i < particleCount; i++){\n");
      out.write("      const particle = document.createElement('div');\n");
      out.write("      particle.classList.add('particle');\n");
      out.write("      const size = Math.random() * 6 + 4; // 4px - 10px\n");
      out.write("      particle.style.width = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${size}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("px`;\n");
      out.write("      particle.style.height = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${size}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("px`;\n");
      out.write("      particle.style.left = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${Math.random() * 100}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("%`;\n");
      out.write("      particle.style.animationDuration = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${Math.random() * 10 + 10}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("s`;\n");
      out.write("      particle.style.animationDelay = `");
      out.write((java.lang.String) org.apache.jasper.runtime.PageContextImpl.evaluateExpression("${Math.random() * 10}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("s`;\n");
      out.write("      particlesContainer.appendChild(particle);\n");
      out.write("    }\n");
      out.write("  </script>\n");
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
