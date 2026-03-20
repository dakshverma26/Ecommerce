<%@ page import="java.sql.*, java.util.*, javax.servlet.http.*,Product.* " %>
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    // Session Validation
     session = request.getSession(false);
    if(session == null || session.getAttribute("Customer_name") == null){
        response.sendRedirect("BuyerLog.jsp");
        return;
    }

    String email = (String) session.getAttribute("Customer_name");

    ArrayList orderList = (ArrayList) session.getAttribute("orderList"); // raw type
    int totalAmount = 0;

    if(orderList != null){
        for(int i = 0; i < orderList.size(); i++){
            Product p = (Product) orderList.get(i); // cast needed in Java 1.4
            if(p.getSelect() && p.getQuantitySelected() > 0){
                totalAmount += p.getPrice() * p.getQuantitySelected();
            }
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment Page</title>

<style>
body { font-family: Poppins, sans-serif; background:#f9fafc; text-align:center; padding:40px; }
#loading { display:none; position:fixed; top:0; left:0; width:100%; height:100%; background: rgba(255,255,255,0.9); text-align:center; padding-top:200px; font-size:24px; color:#007bff; }
button { background:#007bff; color:white; border:none; padding:10px 20px; border-radius:6px; cursor:pointer; }
button:hover { background:#0056b3; }
.amount-box { font-size:22px; font-weight:bold; color:#0d47a1; margin-top:20px; }
.qr-box { width:260px; height:260px; margin:auto; margin-top:20px; background:white; padding:10px; border-radius:12px; box-shadow:0 4px 10px rgba(0,0,0,0.2); }
</style>

<script type="text/javascript">

var customerEmail = "<%= email %>";  
var amount = <%= totalAmount %>;    // insert numeric value without quotes

function startPayment(){
    var loadingDiv = document.getElementById('loading');
    loadingDiv.style.display = 'block';
    loadingDiv.innerHTML = "⏳ Waiting for Admin Confirmation...";

    var xhr = new XMLHttpRequest();
    xhr.open("POST", "SendRequest.jsp", true);
    xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

    xhr.onreadystatechange = function(){
        if(xhr.readyState == 4 && xhr.status == 200){
            checkStatus();
        } else if(xhr.readyState == 4){
            loadingDiv.innerHTML = "❌ Error sending request!";
        }
    };

    xhr.send("email=" + encodeURIComponent(customerEmail) + "&message=" + encodeURIComponent(amount));
}

function checkStatus(){
    var loadingDiv = document.getElementById('loading');

    var xhr = new XMLHttpRequest();
    xhr.open("GET", "CheckStatus.jsp", true);

    xhr.onreadystatechange = function(){
        if(xhr.readyState == 4 && xhr.status == 200){

            var data = xhr.responseText;

            if(data.indexOf("::") == -1){
                loadingDiv.innerHTML = "❌ Invalid response from server!";
                setTimeout(checkStatus, 5000);
                return;
            }

            var parts = data.split("::");
            var status = parts[0].replace(/^\s+|\s+$/g, '');
            var emailReturned = parts[1].replace(/^\s+|\s+$/g, '');

            if(status == "Approved"){
                loadingDiv.innerHTML = "✔ Thank you for your payment! Redirecting...";

                var clearXhr = new XMLHttpRequest();
                clearXhr.open("GET", "ClearSession.jsp", true);
                clearXhr.onreadystatechange = function(){
                    if(clearXhr.readyState == 4){
                        setTimeout(function(){ window.location.href = "Customer_interface.jsp"; }, 1500);
                    }
                };
                clearXhr.send(null);

            } else if(status == "Declined"){
                loadingDiv.innerHTML = "❌ Payment Declined!";
            } else if(status == "Pending"){
                setTimeout(checkStatus, 3000);
            } else {
                loadingDiv.innerHTML = "❌ Unknown status: " + status;
                setTimeout(checkStatus, 5000);
            }

        } else if(xhr.readyState == 4){
            loadingDiv.innerHTML = "❌ Error checking status!";
            setTimeout(checkStatus, 5000);
        }
    };

    xhr.send(null);
}

</script>

</head>
<body>

<h2>💳 Scan & Pay</h2>

<div class="qr-box">
    <img src="DakshQR.jpg" style="width:100%; height:100%; object-fit:contain;" />
</div>

<div class="amount-box">Total Amount: ₹ <%= totalAmount %></div>

<br>
<button onclick="startPayment()">Send Payment Request</button>

<div id="loading">⏳ Waiting for Admin Confirmation...</div>

</body>
</html>
