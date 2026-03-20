    <!doctype html>
<html lang="en">
<head>
  <title>Buyer Center ? Login/Register</title>
  <link href="buyerc.css" rel="stylesheet" />
</head>
<body>
  <div class="wrap">
    <main class="card" aria-labelledby="welcomeTitle">
      <section class="left">
        <div class="brand" aria-label="Brand">
          <div class="logo-text">Thanks for Chossing our Platform</div>
          <span class="badge">Happy Shopping</span>
        </div>
        <form action="BRegister.jsp">
        <div class="tabs">
          <div class="tab active" data-tab="login">Login</div>
          <a href="index.html"></a>
          <button class="btn" type="submit" class="tab active">Register</button>
          </div>
         </form>
        <form class="form" id="loginForm"  action="BuyerLog2.jsp">
          <label class="input">
            <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="2" y="4" width="20" height="16" rx="3"/><path d="M22 7L12 13 2 7"/></svg>
            <input type="email" placeholder="Your Email Address" required aria-label="Email address" name="Email" />
            
          </label>
          <label class="input">
            <svg class="icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="11" width="18" height="11" rx="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4"/></svg>
            <input id="pwdLogin" type="password" placeholder="Password"  name="Password" required aria-label="Password" />
            <button class="peek" type="button" onclick="togglePwd('pwdLogin', this)"><svg width="20" height="20" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8S1 12 1 12z"/><circle cx="12" cy="12" r="3"/></svg></button>
          </label>
          <div class="actions">
            <button class="btn" type="submit">Login</button>
          </div>
         <div class="actions">
          <button class="btn" type="button" onclick="goBack()">Back</button>
        </div>
          <div class="links">
            <span><a href="#"></a></span>
          </div>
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