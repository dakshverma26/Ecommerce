<!DOCTYPE html>
<html lang="en">
<%@ page import="java.util.*" %>
<%@ page import="java.io.*, java.sql.*, javax.servlet.http.*, javax.servlet.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Logout logic
    String action = request.getParameter("action");
    if ("logout".equals(action)) {
        session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect("Sellerlog.jsp"); 
        return;
    }
%>

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Seller Dashboard | Inventory Management</title>

    <link href="selleric.css" rel="stylesheet">
</head>

<body>
    <%
        // Session Check logic remains the same
        session = request.getSession(false);
        if (session == null || session.getAttribute("Email") == null) {
            response.sendRedirect("Sellerlog.jsp"); 
            return;
        }
        String sellerEmail = (String)session.getAttribute("Email");
        String sellerName = sellerEmail.replaceAll("@gmail.com","");
    %>

    <div class="sidebar">
        <div>
            <div class="logo-section">
                <h1><i class="fas fa-cubes"></i>Seller</h1> </div>
            
            <ul class="nav-links">
                <li><a href="Seller_Interface.jsp" class="active"><i class="fas fa-home"></i> Dashboard</a></li> <li><a href="Seller_Add_Interface.jsp"><i class="fas fa-box-open"></i> Add New Product</a></li>
                <li><a href="View_Products.jsp"><i class="fas fa-th-list"></i> View All Products</a></li> <li><a href="Seller_Interface.jsp"><i class="fas fa-warehouse"></i> Inventory</a></li>
                <li><a href="View_List_U.jsp"><i class="fas fa-pencil-alt"></i> Update Product</a></li> <li><a href="Delete_List.jsp"><i class="fas fa-trash-alt"></i> Delete Product</a></li>
            </ul>
        </div>

        <div class="footer" style="background: none; border-top: 1px solid rgba(255, 255, 255, 0.2); color: rgba(255, 255, 255, 0.8);">
            <p>&copy; 2025 SellerPro</p>
        </div>
    </div>

    <div class="main-container">

        <div class="top-header">
            <div class="welcome-message">
                <h2>Hello,<%= sellerName %>!</h2>
            </div>
            <div class="user-controls">
                <button class="logout-btn" onclick="destroySessionAndRedirect()">
                    <i class="fas fa-sign-out-alt"></i> Logout
                </button>
            </div>
        </div>

        <div class="dashboard-content">
         <div class="image-container">
    <img src="4aa8f45f74b347302309da315df7ce2d.jpg" alt="Inventory Image">
</div>
            </div>
            </div>
         
    <script>
        function destroySessionAndRedirect() {
            window.location.href = 'Seller_Interface.jsp?action=logout';
        }
    </script>
</body>
</html>