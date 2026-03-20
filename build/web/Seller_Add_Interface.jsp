<!DOCTYPE html>
<html lang="en">
<%@ page import="java.util.*" %>
<%
    session = request.getSession(false);
    if (session == null || session.getAttribute("Email") == null) {
        response.sendRedirect("Sellerlog.jsp");
        return;
    }
%>

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
   <link href="addc.css" rel="stylesheet">
    <title>Add Item</title>
   
 
</head>

<body>
    <div class="form-container">
        <div class="glow one"></div>
        <div class="glow two"></div>

        <h2>Add New Item</h2>

        <form action="Seller_Add_Database" method="post" enctype="multipart/form-data">
            <div class="form-group">
                <label for="name">Item Name</label>
                <input type="text" name="name" id="name" placeholder="Enter item name" required>
            </div>

            <div class="form-group">
                <label for="category">Category</label>
                <select name="category" id="category" required>
                    <option value="">-- Select Category --</option>
                    <option value="Grocery">Grocery</option>
                    <option value="Daily Products">Daily Products</option>
                    <option value="Dairy Products">Dairy Products</option>
                    <option value="Cosmetics Products">Cosmetics Products</option>
                </select>
            </div>

            <div class="form-group">
                <label for="quantity">Quantity</label>
                <input type="number" name="quantity" id="quantity" placeholder="Enter quantity" required>
            </div>

            <div class="form-group">
                <label for="image">Item Image</label>
                <input type="file" name="image" id="image" accept="image/*" required>
            </div>

            <div class="form-group">
                <label for="price">Price (?)</label>
                <input type="number" name="price" id="price" placeholder="Enter price" required>
            </div>

            <div class="form-group">
                <label for="expiry">Expiry Date</label>
                <input type="date" name="expiry" id="expiry" required>
            </div>

            <button type="submit" class="submit-btn">Add Item</button>
        </form>

        <div class="footer">
            © 2025 <span>Agresh</span> | Designed with
        </div>
    </div>
</body>
</html>
