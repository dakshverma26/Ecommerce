package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Adminlog_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write("    <!doctype html>\r\n");
      out.write("<html lang=\"en\">\r\n");
      out.write("<head>\r\n");
      out.write("  <title>Buyer Center ? Login/Register</title>\r\n");
      out.write("  <link href=\"https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap\" rel=\"stylesheet\" />\r\n");
      out.write("  <style>\r\n");
      out.write("    :root{\r\n");
      out.write("      --bg1:#67b3f3;\r\n");
      out.write("      --bg2:#6bd28f;\r\n");
      out.write("      --card:#ffffff;\r\n");
      out.write("      --text:#2b2f36;\r\n");
      out.write("      --muted:#6b7280;\r\n");
      out.write("      --line:#e5e7eb;\r\n");
      out.write("      --accent:#7ecd8d;\r\n");
      out.write("      --accent-hover:#69b678;\r\n");
      out.write("      --link:#1b84ff;\r\n");
      out.write("      --shadow: 0 20px 60px rgba(20, 27, 45, .15);\r\n");
      out.write("      --radius: 18px;\r\n");
      out.write("    }\r\n");
      out.write("    * { box-sizing: border-box; }\r\n");
      out.write("    html,body{height:100%}\r\n");
      out.write("    body{\r\n");
      out.write("      margin:0;\r\n");
      out.write("      font-family: Inter, system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial, \"Apple Color Emoji\", \"Segoe UI Emoji\";\r\n");
      out.write("      color:var(--text);\r\n");
      out.write("      background: radial-gradient(90% 110% at 10% 10%, rgba(255,255,255,.2) 0%, rgba(255,255,255,0) 60%),\r\n");
      out.write("                  linear-gradient(135deg, var(--bg1), var(--bg2));\r\n");
      out.write("    }\r\n");
      out.write("    .wrap{\r\n");
      out.write("      min-height:100vh;\r\n");
      out.write("      display:grid;\r\n");
      out.write("      place-items:center;\r\n");
      out.write("      padding:32px;\r\n");
      out.write("    }\r\n");
      out.write("    .card{\r\n");
      out.write("      width:min(1100px, 100%);\r\n");
      out.write("      background:var(--card);\r\n");
      out.write("      border-radius:24px;\r\n");
      out.write("      box-shadow:var(--shadow);\r\n");
      out.write("      overflow:hidden;\r\n");
      out.write("      display:grid;\r\n");
      out.write("      grid-template-columns: 1.1fr 1fr; \r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    /* Left / Form */\r\n");
      out.write("    .left{\r\n");
      out.write("      padding:56px 56px 28px;\r\n");
      out.write("      display:flex; flex-direction:column; gap:28px;\r\n");
      out.write("    }\r\n");
      out.write("    .brand{ display:flex; align-items:center; gap:12px; }\r\n");
      out.write("    .logo-text{ font-weight:700; font-size:28px; letter-spacing:.2px; }\r\n");
      out.write("    .badge{ font-size:12px; background:#ffcf7d; color:#6b4e00; padding:4px 8px; border-radius:6px; font-weight:700; }\r\n");
      out.write("\r\n");
      out.write("    h1{ font-size:20px; margin:8px 0 4px; }\r\n");
      out.write("    .sub{ color:var(--muted); font-size:14px; }\r\n");
      out.write("\r\n");
      out.write("    .tabs{\r\n");
      out.write("      display:flex;\r\n");
      out.write("      gap:12px;\r\n");
      out.write("      margin-bottom:16px;\r\n");
      out.write("    }\r\n");
      out.write("    .tab{\r\n");
      out.write("      padding:8px 16px;\r\n");
      out.write("      cursor:pointer;\r\n");
      out.write("      border-bottom:3px solid transparent;\r\n");
      out.write("      font-weight:600;\r\n");
      out.write("      color:var(--muted);\r\n");
      out.write("      transition: all 0.2s ease;\r\n");
      out.write("    }\r\n");
      out.write("    .tab.active{\r\n");
      out.write("      border-color:var(--accent);\r\n");
      out.write("      color:var(--text);\r\n");
      out.write("    }\r\n");
      out.write("\r\n");
      out.write("    .form{ display:grid; gap:14px; margin-top:4px; }\r\n");
      out.write("    .input{ position:relative; }\r\n");
      out.write("    .input input{\r\n");
      out.write("      width:100%;\r\n");
      out.write("      height:44px;\r\n");
      out.write("      padding:0 44px 0 42px;\r\n");
      out.write("      background:#fff;\r\n");
      out.write("      border:1px solid var(--line);\r\n");
      out.write("      border-radius:10px;\r\n");
      out.write("      font-size:14px;\r\n");
      out.write("      outline:none;\r\n");
      out.write("      transition:border .2s, box-shadow .2s;\r\n");
      out.write("    }\r\n");
      out.write("    .input input:focus{\r\n");
      out.write("      border-color:#b3d7ff;\r\n");
      out.write("      box-shadow:0 0 0 3px rgba(27,132,255,.15);\r\n");
      out.write("    }\r\n");
      out.write("    .icon{\r\n");
      out.write("      position:absolute; left:12px; top:50%; transform:translateY(-50%);\r\n");
      out.write("      width:18px; height:18px; opacity:.6;\r\n");
      out.write("    }\r\n");
      out.write("    .peek{\r\n");
      out.write("      position:absolute; right:10px; top:50%; transform:translateY(-50%);\r\n");
      out.write("      background:none; border:none; padding:6px; cursor:pointer; opacity:.6;\r\n");
      out.write("    }\r\n");
      out.write("    .peek:hover{ opacity:.9; }\r\n");
      out.write("\r\n");
      out.write("    .actions{ display:grid; gap:12px; margin-top:6px; }\r\n");
      out.write("    .btn{\r\n");
      out.write("      height:42px; border:none; border-radius:10px; cursor:pointer;\r\n");
      out.write("      background:var(--accent);\r\n");
      out.write("      color:white; font-weight:600; font-size:15px;\r\n");
      out.write("      transition:transform .02s ease, background .2s;\r\n");
      out.write("      box-shadow:0 8px 20px rgba(106, 194, 129, .35);\r\n");
      out.write("    }\r\n");
      out.write("    .btn:active{ transform:translateY(1px); }\r\n");
      out.write("    .btn:hover{ background:var(--accent-hover); }\r\n");
      out.write("\r\n");
      out.write("    .links{ display:flex; justify-content:space-between; align-items:center; gap:12px; color:var(--muted); font-size:13px; margin-top:4px; }\r\n");
      out.write("    a{ color:var(--link); text-decoration:none; }\r\n");
      out.write("    a:hover{ text-decoration:underline; }\r\n");
      out.write("\r\n");
      out.write("    .footer{ color:#9aa1ab; font-size:12px; text-align:center; margin-top:auto; padding-top:12px; }\r\n");
      out.write("\r\n");
      out.write("    /* Right / Illustration */\r\n");
      out.write("    .right{\r\n");
      out.write("      padding:56px 56px 56px 0;\r\n");
      out.write("      display:grid; place-items:center;\r\n");
      out.write("      background: radial-gradient(60% 60% at 70% 30%, rgba(27,132,255,.07), transparent 60%);\r\n");
      out.write("    }\r\n");
      out.write("    .hero{ max-width:480px; width:100%; }\r\n");
      out.write("    .tagline{ margin-top:18px; line-height:1.1; }\r\n");
      out.write("    .tagline .big{ font-size:44px; font-weight:700; }\r\n");
      out.write("    .tagline .brand{ color:#ff3d5a; font-weight:800; }\r\n");
      out.write("\r\n");
      out.write("    /* Responsive */\r\n");
      out.write("    @media (max-width: 980px){\r\n");
      out.write("      .card{ grid-template-columns: 1fr; }\r\n");
      out.write("      .right{ display:none; }\r\n");
      out.write("      .left{ padding:40px 28px 22px; }\r\n");
      out.write("    }\r\n");
      out.write("    .warning {\r\n");
      out.write("      color: #721c24;\r\n");
      out.write("      background-color: #f8d7da;\r\n");
      out.write("      border: 1px solid #f5c6cb;\r\n");
      out.write("      padding: 10px;\r\n");
      out.write("      margin-top: 10px;\r\n");
      out.write("      border-radius: 5px;\r\n");
      out.write("      display: none; /* By default hidden */\r\n");
      out.write("    }\r\n");
      out.write("  </style>\r\n");
      out.write("</head>\r\n");
      out.write("<body>\r\n");
      out.write("  <div class=\"wrap\">\r\n");
      out.write("    <main class=\"card\" aria-labelledby=\"welcomeTitle\">\r\n");
      out.write("      <section class=\"left\">\r\n");
      out.write("        <div class=\"brand\" aria-label=\"Brand\">\r\n");
      out.write("          <div class=\"logo-text\">Login Admin Password</div>\r\n");
      out.write(" \r\n");
      out.write("        </div>\r\n");
      out.write("         <form class=\"form\" id=\"loginForm\"  action=\"AdminLog2.jsp\">\r\n");
      out.write("          <label class=\"input\">\r\n");
      out.write("            <svg class=\"icon\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><rect x=\"2\" y=\"4\" width=\"20\" height=\"16\" rx=\"3\"/><path d=\"M22 7L12 13 2 7\"/></svg>\r\n");
      out.write("            <input type=\"email\" placeholder=\"Your Email Address\" required aria-label=\"Email address\" name=\"Email\" />\r\n");
      out.write("            \r\n");
      out.write("          </label>\r\n");
      out.write("          <label class=\"input\">\r\n");
      out.write("            <svg class=\"icon\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><rect x=\"3\" y=\"11\" width=\"18\" height=\"11\" rx=\"2\"/><path d=\"M7 11V7a5 5 0 0 1 10 0v4\"/></svg>\r\n");
      out.write("            <input id=\"pwdLogin\" type=\"password\" placeholder=\"Password\"  name=\"Password\" required aria-label=\"Password\" />\r\n");
      out.write("            <button class=\"peek\" type=\"button\" onclick=\"togglePwd('pwdLogin', this)\"><svg width=\"20\" height=\"20\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><path d=\"M1 12s4-8 11-8 11 8 11 8-4 8-11 8S1 12 1 12z\"/><circle cx=\"12\" cy=\"12\" r=\"3\"/></svg></button>\r\n");
      out.write("          </label>\r\n");
      out.write("          <div class=\"actions\">\r\n");
      out.write("            <button class=\"btn\" type=\"submit\">Login</button>\r\n");
      out.write("          </div>\r\n");
      out.write("         <div class=\"actions\">\r\n");
      out.write("          <button class=\"btn\" type=\"button\" onclick=\"goBack()\">Back</button>\r\n");
      out.write("        </div>\r\n");
      out.write("          <div class=\"links\">\r\n");
      out.write("            <span><a href=\"#\">Forgot Password?</a></span>\r\n");
      out.write("          </div>\r\n");
      out.write("             </section>\r\n");
      out.write("        <aside class=\"right\" aria-hidden=\"true\">\r\n");
      out.write("        <div>\r\n");
      out.write("          <svg class=\"hero\" viewBox=\"0 0 540 380\" xmlns=\"http://www.w3.org/2000/svg\">\r\n");
      out.write("            <g>\r\n");
      out.write("              <rect x=\"90\" y=\"210\" rx=\"28\" ry=\"28\" width=\"360\" height=\"150\" fill=\"#1f2a37\"/>\r\n");
      out.write("              <rect x=\"110\" y=\"228\" rx=\"18\" ry=\"18\" width=\"320\" height=\"114\" fill=\"#0f172a\"/>\r\n");
      out.write("              <rect x=\"125\" y=\"245\" width=\"290\" height=\"15\" rx=\"6\" fill=\"#e5e7eb\"/>\r\n");
      out.write("              <rect x=\"125\" y=\"266\" width=\"220\" height=\"15\" rx=\"6\" fill=\"#cbd5e1\"/>\r\n");
      out.write("              <rect x=\"125\" y=\"287\" width=\"180\" height=\"15\" rx=\"6\" fill=\"#94a3b8\"/>\r\n");
      out.write("            </g>\r\n");
      out.write("          </svg>\r\n");
      out.write("          <div class=\"tagline\"><div class=\"big\">Grow your business<br/></div></div>\r\n");
      out.write("        </div>\r\n");
      out.write("      </aside>\r\n");
      out.write("        <script>\r\n");
      out.write("            function goBack()\r\n");
      out.write("            {\r\n");
      out.write("            window.location.href=\"Log.jsp\"; \r\n");
      out.write("            }\r\n");
      out.write("            function togglePwd(id, btn){\r\n");
      out.write("      const input = document.getElementById(id);\r\n");
      out.write("      input.type = input.type === 'password' ? 'text' : 'password';\r\n");
      out.write("            }\r\n");
      out.write("        </script>\r\n");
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
