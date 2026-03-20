<%@ page import="java.io.*, java.sql.*, javax.servlet.http.*, javax.servlet.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="viewlist.css" rel="stylesheet">
    <title>Product Inventory</title>

    
</head>
<body>

<div class="container">
    <h2>Your Product Inventory 🛒</h2>

    <div class="scrollable">
        <%
             session = request.getSession(false);
            if (session == null || session.getAttribute("Email") == null) {
                out.print("<h3 style='color:red;text-align:center;'>Session expired! Please log in again.</h3>");
                response.sendRedirect("Sellerlog.jsp");
            } else {
                String seller = ((String) session.getAttribute("Email")).replaceAll("@gmail.com", "").toUpperCase().trim();
                String sellerSafe = seller.replaceAll("[^a-zA-Z0-9]", "_");
                String BASE_UPLOAD_DIR = "Photos";

                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false",
                        "root", "root"
                    );

                    String query = "SELECT Name, Category, Quantity, Image_Name, Image_Path, Price, Expiry FROM seller_" + sellerSafe;
                            PreparedStatement ps = con.prepareStatement(query);
                            ResultSet rs = ps.executeQuery();

                            boolean found = false;
                            while (rs.next()) {
                                found = true;
                                String name = rs.getString("Name");
                                String category = rs.getString("Category");
                                int quantity = rs.getInt("Quantity");
                                String imageName = rs.getString("Image_Name");
                                String imagePath = rs.getString("Image_Path");
                                int price = rs.getInt("Price");
                                String expiry = rs.getString("Expiry");

                                String fullPath = imagePath + "/" + imageName; // Photos/sellerFolder/image.jpg
                %>

                <div class="product-card">
                    <div class="product-img">
                        <img src="<%= fullPath %>" alt="<%= name %>">
                    </div>
                    <div class="product-info">
                        <h3><%= name %></h3>
                        <p><strong>Category:</strong> <%= category %></p>
                        <p><strong>Quantity:</strong> <%= quantity %></p>
                        <p><strong>Price:</strong> ₹<%= price %></p>
                        <p><strong>Expiry:</strong> <%= expiry %></p>
                    </div>
                </div>

                <%
                            }
                            if (!found) {
                                out.print("<h3 style='text-align:center;color:gray;'>No products found in your inventory.</h3>");
                            }
                            rs.close();
                            ps.close();
                            con.close();
                        } catch (Exception e) {
                            out.print("<h3 style='color:red;text-align:center;'>Error: " + e.getMessage() + "</h3>");
                            e.printStackTrace();
                        }
                    }
                %>
            </div>

            <a href="Seller_Interface.jsp" class="back-btn">← Back</a>
        </div>

</body>
</html>
