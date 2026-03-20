<!doctype html>
<html lang="en">
<head>
  <title>Seller Center ? Login/Register</title>
  <link href="sellerc.css" rel="stylesheet">
</head>
<body>
  <div class="wrap">
    <main class="card" aria-labelledby="welcomeTitle">
      <section class="left">
        <div class="brand" aria-label="Brand">
          <div class="logo-text">Seller</div>
          <span class="badge">SELLER CENTER</span>
        </div>

        <form action="SRegister.jsp">
        <div class="tabs">
          <div class="tab active" data-tab="login">Login</div>
          <a href="index.html"></a>
          <button class="btn" type="submit">Register</button>
          </div>
         </form>

        <!-- LOGIN FORM -->
        <form class="form" id="loginForm" action="SellerLog2.jsp">
          <label class="input">
            <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="2" y="4" width="20" height="16" rx="3"/><path d="M22 7L12 13 2 7"/></svg>
            <input type="email" name="N1" placeholder="Your Email Address" required />
          </label>
          <label class="input">
            <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="11" width="18" height="11" rx="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4"/></svg>
            <input id="pwdLogin" name="N2" type="password" placeholder="Password" required />
          </label>
          <div class="actions">
            <button class="btn" type="submit">Login</button>
          </div>
		  <div class="actions">
          <button class="btn" type="button" onclick="goBack()">Back</button>
        </div>
          <div class="links">
            <span><a href="Log.jsp"></a></span>
          </div>
        </form>
         </section>
        <aside class="right" aria-hidden="true">
        <div>
          <svg class="hero" viewBox="0 0 540 380" xmlns="http://www.w3.org/2000/svg">
            <g>
              <rect x="90" y="210" rx="28" ry="28" width="360" height="150" fill="#1f2a37"/>
              <rect x="110" y="228" rx="18" ry="18" width="320" height="114" fill="#0f172a"/>
              <rect x="125" y="245" width="290" height="15" rx="6" fill="#e5e7eb"/>
              <rect x="125" y="266" width="220" height="15" rx="6" fill="#cbd5e1"/>
              <rect x="125" y="287" width="180" height="15" rx="6" fill="#94a3b8"/>
            </g>
          </svg>
          <div class="tagline"><div class="big">Grow your business<br/></div></div>
        </div>
      </aside>
            <script>
            function goBack()
            {
                window.location.href="Log.jsp"; 
            }
             function togglePwd(id, btn){
      const input = document.getElementById(id);
      input.type = input.type === 'password' ? 'text' : 'password';
            }
        </script>
</body>
</html>
