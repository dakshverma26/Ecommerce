package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Sellerlog_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("<!doctype html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <title>Seller Center ? Login/Register</title>\n");
      out.write("  <link href=\"\" rel=\"stylesheet\" />\n");
      out.write("  <style>\n");
      out.write("    :root{\n");
      out.write("      --bg1:#8e44ad; /* purple */\n");
      out.write("      --bg2:#ff6b81; /* pink */\n");
      out.write("      --bg3:#f39c12; /* orange */\n");
      out.write("      --card:#ffffff;\n");
      out.write("      --text:#2b2f36;\n");
      out.write("      --muted:#6b7280;\n");
      out.write("      --line:#e5e7eb;\n");
      out.write("      --accent:#ff7f50; /* button */\n");
      out.write("      --accent-hover:#e67345;\n");
      out.write("      --link:#1b84ff;\n");
      out.write("      --shadow: 0 20px 60px rgba(20, 27, 45, .15);\n");
      out.write("      --radius: 18px;\n");
      out.write("    }\n");
      out.write("    * { box-sizing: border-box; }\n");
      out.write("    html,body{height:100%}\n");
      out.write("    body{\n");
      out.write("      margin:0;\n");
      out.write("      font-family: Inter, system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial, \"Apple Color Emoji\", \"Segoe UI Emoji\";\n");
      out.write("      color:var(--text);\n");
      out.write("      background: radial-gradient(90% 110% at 10% 10%, rgba(255,255,255,.2) 0%, rgba(255,255,255,0) 60%),\n");
      out.write("                  linear-gradient(135deg, var(--bg1), var(--bg2), var(--bg3));\n");
      out.write("    }\n");
      out.write("    .wrap{\n");
      out.write("      min-height:100vh;\n");
      out.write("      display:grid;\n");
      out.write("      place-items:center;\n");
      out.write("      padding:32px;\n");
      out.write("    }\n");
      out.write("    .card{\n");
      out.write("      width:min(1100px, 100%);\n");
      out.write("      background:var(--card);\n");
      out.write("      border-radius:24px;\n");
      out.write("      box-shadow:var(--shadow);\n");
      out.write("      overflow:hidden;\n");
      out.write("      display:grid;\n");
      out.write("      grid-template-columns: 1.1fr 1fr; \n");
      out.write("    }\n");
      out.write("\n");
      out.write("    /* Left / Form */\n");
      out.write("    .left{\n");
      out.write("      padding:56px 56px 28px;\n");
      out.write("      display:flex; flex-direction:column; gap:28px;\n");
      out.write("    }\n");
      out.write("    .brand{ display:flex; align-items:center; gap:12px; }\n");
      out.write("    .logo-text{ font-weight:700; font-size:28px; letter-spacing:.2px; }\n");
      out.write("    .badge{ font-size:12px; background:#ffcf7d; color:#6b4e00; padding:4px 8px; border-radius:6px; font-weight:700; }\n");
      out.write("\n");
      out.write("    h1{ font-size:20px; margin:8px 0 4px; }\n");
      out.write("    .sub{ color:var(--muted); font-size:14px; }\n");
      out.write("\n");
      out.write("    .tabs{\n");
      out.write("      display:flex;\n");
      out.write("      gap:12px;\n");
      out.write("      margin-bottom:16px;\n");
      out.write("    }\n");
      out.write("    .tab{\n");
      out.write("      padding:8px 16px;\n");
      out.write("      cursor:pointer;\n");
      out.write("      border-bottom:3px solid transparent;\n");
      out.write("      font-weight:600;\n");
      out.write("      color:var(--muted);\n");
      out.write("      transition: all 0.2s ease;\n");
      out.write("    }\n");
      out.write("    .tab.active{\n");
      out.write("      border-color:var(--accent);\n");
      out.write("      color:var(--text);\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .form{ display:grid; gap:14px; margin-top:4px; }\n");
      out.write("    .input{ position:relative; }\n");
      out.write("    .input input{\n");
      out.write("      width:100%;\n");
      out.write("      height:44px;\n");
      out.write("      padding:0 44px 0 42px;\n");
      out.write("      background:#fff;\n");
      out.write("      border:1px solid var(--line);\n");
      out.write("      border-radius:10px;\n");
      out.write("      font-size:14px;\n");
      out.write("      outline:none;\n");
      out.write("      transition:border .2s, box-shadow .2s;\n");
      out.write("    }\n");
      out.write("    .input input:focus{\n");
      out.write("      border-color:#b3d7ff;\n");
      out.write("      box-shadow:0 0 0 3px rgba(27,132,255,.15);\n");
      out.write("    }\n");
      out.write("    .icon{\n");
      out.write("      position:absolute; left:12px; top:50%; transform:translateY(-50%);\n");
      out.write("      width:18px; height:18px; opacity:.6;\n");
      out.write("    }\n");
      out.write("    .peek{\n");
      out.write("      position:absolute; right:10px; top:50%; transform:translateY(-50%);\n");
      out.write("      background:none; border:none; padding:6px; cursor:pointer; opacity:.6;\n");
      out.write("    }\n");
      out.write("    .peek:hover{ opacity:.9; }\n");
      out.write("\n");
      out.write("    .actions{ display:grid; gap:12px; margin-top:6px; }\n");
      out.write("    .btn{\n");
      out.write("      height:42px; border:none; border-radius:10px; cursor:pointer;\n");
      out.write("      background:var(--accent);\n");
      out.write("      color:white; font-weight:600; font-size:15px;\n");
      out.write("      transition:transform .02s ease, background .2s;\n");
      out.write("      box-shadow:0 8px 20px rgba(106, 194, 129, .35);\n");
      out.write("    }\n");
      out.write("    .btn:active{ transform:translateY(1px); }\n");
      out.write("    .btn:hover{ background:var(--accent-hover); }\n");
      out.write("\n");
      out.write("    .links{ display:flex; justify-content:space-between; align-items:center; gap:12px; color:var(--muted); font-size:13px; margin-top:4px; }\n");
      out.write("    a{ color:var(--link); text-decoration:none; }\n");
      out.write("    a:hover{ text-decoration:underline; }\n");
      out.write("\n");
      out.write("    .footer{ color:#9aa1ab; font-size:12px; text-align:center; margin-top:auto; padding-top:12px; }\n");
      out.write("\n");
      out.write("    /* Right / Illustration */\n");
      out.write("    .right{\n");
      out.write("      padding:56px 56px 56px 0;\n");
      out.write("      display:grid; place-items:center;\n");
      out.write("      background: radial-gradient(60% 60% at 70% 30%, rgba(27,132,255,.07), transparent 60%);\n");
      out.write("    }\n");
      out.write("    .hero{ max-width:480px; width:100%; }\n");
      out.write("    .tagline{ margin-top:18px; line-height:1.1; }\n");
      out.write("    .tagline .big{ font-size:44px; font-weight:700; }\n");
      out.write("    .tagline .brand{ color:#ff3d5a; font-weight:800; }\n");
      out.write("\n");
      out.write("    /* Responsive */\n");
      out.write("    @media (max-width: 980px){\n");
      out.write("      .card{ grid-template-columns: 1fr; }\n");
      out.write("      .right{ display:none; }\n");
      out.write("      .left{ padding:40px 28px 22px; }\n");
      out.write("    }\n");
      out.write("     .warning {\n");
      out.write("      color: #721c24;\n");
      out.write("      background-color: #f8d7da;\n");
      out.write("      border: 1px solid #f5c6cb;\n");
      out.write("      padding: 10px;\n");
      out.write("      margin-top: 10px;\n");
      out.write("      border-radius: 5px;\n");
      out.write("      display: none; /* By default hidden */\n");
      out.write("    }\n");
      out.write("    \n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("  <div class=\"wrap\">\n");
      out.write("    <main class=\"card\" aria-labelledby=\"welcomeTitle\">\n");
      out.write("      <section class=\"left\">\n");
      out.write("        <div class=\"brand\" aria-label=\"Brand\">\n");
      out.write("          <div class=\"logo-text\">Seller</div>\n");
      out.write("          <span class=\"badge\">SELLER CENTER</span>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <form action=\"SRegister.jsp\">\n");
      out.write("        <div class=\"tabs\">\n");
      out.write("          <div class=\"tab active\" data-tab=\"login\">Login</div>\n");
      out.write("          <a href=\"index.html\"></a>\n");
      out.write("          <button class=\"btn\" type=\"submit\">Register</button>\n");
      out.write("          </div>\n");
      out.write("         </form>\n");
      out.write("\n");
      out.write("        <!-- LOGIN FORM -->\n");
      out.write("        <form class=\"form\" id=\"loginForm\" action=\"SellerLog2.jsp\">\n");
      out.write("          <label class=\"input\">\n");
      out.write("            <svg class=\"icon\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\"><rect x=\"2\" y=\"4\" width=\"20\" height=\"16\" rx=\"3\"/><path d=\"M22 7L12 13 2 7\"/></svg>\n");
      out.write("            <input type=\"email\" name=\"N1\" placeholder=\"Your Email Address\" required />\n");
      out.write("          </label>\n");
      out.write("          <label class=\"input\">\n");
      out.write("            <svg class=\"icon\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\"><rect x=\"3\" y=\"11\" width=\"18\" height=\"11\" rx=\"2\"/><path d=\"M7 11V7a5 5 0 0 1 10 0v4\"/></svg>\n");
      out.write("            <input id=\"pwdLogin\" name=\"N2\" type=\"password\" placeholder=\"Password\" required />\n");
      out.write("          </label>\n");
      out.write("          <div class=\"actions\">\n");
      out.write("            <button class=\"btn\" type=\"submit\">Login</button>\n");
      out.write("          </div>\n");
      out.write("\t\t  <div class=\"actions\">\n");
      out.write("          <button class=\"btn\" type=\"button\" onclick=\"goBack()\">Back</button>\n");
      out.write("        </div>\n");
      out.write("          <div class=\"links\">\n");
      out.write("            <span><a href=\"#\">Forgot Password?</a></span>\n");
      out.write("          </div>\n");
      out.write("        </form>\n");
      out.write("         </section>\n");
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
      out.write("            <script>\n");
      out.write("            function goBack()\n");
      out.write("            {\n");
      out.write("                window.location.href=\"Log.jsp\"; \n");
      out.write("            }\n");
      out.write("             function togglePwd(id, btn){\n");
      out.write("      const input = document.getElementById(id);\n");
      out.write("      input.type = input.type === 'password' ? 'text' : 'password';\n");
      out.write("            }\n");
      out.write("        </script>\n");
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
