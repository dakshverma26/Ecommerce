<!doctype html>
<html lang="en">
<head>
  <title>Seller Center ? Login/Register</title>
  <link href="sellerc.css" rel="stylesheet" />
</head>
<body>
  <div class="wrap">
    <main class="card" aria-labelledby="welcomeTitle">
      <section class="left">

        <div class="brand">
          <div class="logo-text">Your Growth, Our Mission.</div>
          <span class="badge">Happy Earning</span>
        </div>

        <form action="Sellerlog.jsp">
          <div class="tabs">
            <button class="btn" type="submit">Login</button>
            <div class="tab active">Register</div>
          </div>
        </form>


        <!-- =========================== -->
        <!-- REGISTRATION FORM STARTS -->
        <!-- =========================== -->

        <form class="form" id="registerForm" action="SellerReg2.jsp" onsubmit="return validateRegisterForm(event)">

          <!-- FULL NAME -->
          <label class="input">
            <input type="text" id="Name" name="Name" placeholder="Full Name"
              value="<%= request.getAttribute("Name") == null ? "" : request.getAttribute("Name") %>"
              required />
          </label>
          <span class="error" id="nameError"></span>


          <!-- CONTACT NUMBER -->
          <label class="input">
            <input type="tel" name="CNo" id="CNo2" maxlength="10" placeholder="Contact No"
              value="<%= request.getAttribute("CNo") == null ? "" : request.getAttribute("CNo") %>"
              required />
          </label>
          <span class="error" id="cnoError"></span>


          <!-- EMAIL -->
          <label class="input">
            <input type="email" id="Email" name="Email" placeholder="Email Address"
              value="<%= request.getAttribute("Email") == null ? "" : request.getAttribute("Email") %>"
              required />
          </label>
          <span class="error" id="emailError"></span>


          <!-- SERVER ERROR -->
          <p id="errorBox" class="warning">
            <%= request.getAttribute("error") == null ? "" : request.getAttribute("error") %>
          </p>

          <script>
            const errorBox = document.getElementById("errorBox");
            if (errorBox.innerText.trim() !== "") {
              errorBox.style.display = "block";
            }
          </script>


          <!-- PASSWORD -->
          <label class="input">
            <input id="pwdRegister1"
                   name="Password"
                   type="password"
                   placeholder="Password"
                   required
                   oninput="pwdRegister2.pattern = this.value" />
          </label>

          <!-- CONFIRM PASSWORD (browser auto checks equality) -->
          <label class="input">
            <input id="pwdRegister2"
                   type="password"
                   placeholder="Confirm Password"
                   required />
          </label>


          <div class="actions">
            <button class="btn" type="submit">Register</button>
          </div>

          <div class="actions">
            <button class="btn" type="button" onclick="goBack()">Back</button>
          </div>

        </form>

        <!-- =========================== -->
        <!-- REGISTRATION FORM ENDS -->
        <!-- =========================== -->

      </section>


      <aside class="right">
        <div>
          <svg class="hero" viewBox="0 0 540 380">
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


      <!-- =========================== -->
      <!-- JAVASCRIPT VALIDATION -->
      <!-- =========================== -->

      <script>

        function goBack() {
          window.location.href = "Log.jsp";
        }

        function validateRegisterForm(event) {
          let isValid = true;

          // Inputs
          const name = document.getElementById("Name").value.trim();
          const cno = document.getElementById("CNo2").value.trim();
          const email = document.getElementById("Email").value.trim();

          // Error fields
          const nameError = document.getElementById("nameError");
          const cnoError = document.getElementById("cnoError");
          const emailError = document.getElementById("emailError");

          // Clear old errors
          nameError.innerHTML = "";
          cnoError.innerHTML = "";
          emailError.innerHTML = "";

          // 1?? NAME VALIDATION
          if (name.length < 3) {
            nameError.innerHTML = "Name must be at least 3 characters";
            nameError.style.color = "red";
            isValid = false;
          }

          // 2?? CONTACT NUMBER VALIDATION
          const phonePattern = /^[6-9][0-9]{9}$/;
          if (!phonePattern.test(cno)) {
            cnoError.innerHTML = "Enter valid 10-digit mobile number";
            cnoError.style.color = "red";
            isValid = false;
          }

          // 3?? EMAIL VALIDATION (GMAIL ONLY)
          const gmailPattern = /^[a-zA-Z0-9._%+-]+@gmail\.com$/;
          if (!gmailPattern.test(email)) {
            emailError.innerHTML = "Enter valid Gmail address";
            emailError.style.color = "red";
            isValid = false;
          }

          // ? Stop submit if anything is invalid
          if (!isValid) {
            event.preventDefault();
            return false;
          }

          return true; // allow submit
        }

      </script>

    </main>
  </div>
</body>
</html>
