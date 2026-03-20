<%@ page import="java.sql.*" %>
<%@ page import="java.util.*" %>
<%@ page import="Product.*" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    // 1️⃣ Get parameters from admin panel
    String idStr = request.getParameter("id");
    String sellerStatusParam = request.getParameter("sellerStatus"); // Approved / Declined

    if(idStr == null || sellerStatusParam == null){
        out.println("Error: Missing parameters.");
        return;
    }

    int requestId = 0;
    try {
        requestId = Integer.parseInt(idStr);
    } catch(Exception e) {
        out.println("Error: Invalid ID format.");
        return;
    }

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root","root"
        );

        // 2️⃣ Fetch current seller status & order data
        ps = con.prepareStatement("SELECT Seller_status_Update, order_data FROM admin_confirmations WHERE id=?");
        ps.setInt(1, requestId);
        rs = ps.executeQuery();

        String orderData = null;
        String currentSellerStatus = "Pending";

        if(rs.next()) {
            currentSellerStatus = rs.getString("Seller_status_Update");
            orderData = rs.getString("order_data");
        }
        rs.close();
        ps.close();

        // 3️⃣ If Declined → directly update seller_status
        if(sellerStatusParam.equals("Declined")) {
            ps = con.prepareStatement("UPDATE admin_confirmations SET Seller_status_Update='Declined' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();
            out.println("Seller status set to Declined manually.");
            return;
        }

        // 4️⃣ If Approved → process order first
        if(orderData == null || orderData.trim().length() == 0) {
            out.println("Error: No order data found for this request.");
            return;
        }

        String[] items = orderData.split(";");
        boolean orderSuccess = true;
        String errorMsg = "";

        for(int i=0; i<items.length; i++) {
            if(items[i].trim().length() == 0) continue;

            String[] parts = items[i].split(",");
            if(parts.length < 4) continue;

            String tableName = parts[0];
            String pidStr = parts[1];
            int qty = 0;
            int price = 0;

            try {
                qty = Integer.parseInt(parts[2]);
                price = Integer.parseInt(parts[3]);
            } catch(Exception e) {
                orderSuccess = false;
                errorMsg = "Invalid quantity/price for product " + pidStr;
                break;
            }

            // Extract productId from pidStr
            String productId = pidStr.replace(tableName, "");

            // 4a️⃣ Update product quantity
            try {
                ps = con.prepareStatement("UPDATE " + tableName + " SET Quantity = Quantity - ? WHERE id=?");
                ps.setInt(1, qty);
                ps.setString(2, productId);
                int updated = ps.executeUpdate();
                ps.close();

                if(updated == 0) {
                    orderSuccess = false;
                    errorMsg = "Product ID " + productId + " not updated in table " + tableName;
                    break;
                }

                // 4b️⃣ Update seller revenue
                String sellerEmail = tableName.replace("seller_", "");
                ps = con.prepareStatement("UPDATE sregister SET total_revenue = total_revenue + ? WHERE Email_id=?");
                ps.setInt(1, qty * price);
                ps.setString(2, sellerEmail);
                ps.executeUpdate();
                ps.close();

            } catch(Exception e) {
                orderSuccess = false;
                errorMsg = "Exception updating product " + productId + ": " + e.getMessage();
                break;
            }
        }

        // 5️⃣ Update Seller_status_Update in DB
        if(orderSuccess) {
            ps = con.prepareStatement("UPDATE admin_confirmations SET Seller_status_Update='Approved' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();

            // ✅ Print success and redirect to adminConfirm.jsp
            out.println("Seller order processed successfully. Status set to Approved.");
            response.sendRedirect("AdminConfirm.jsp");

        } else {
            ps = con.prepareStatement("UPDATE admin_confirmations SET Seller_status_Update='Error' WHERE id=?");
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();
            out.println("Seller order processing failed: " + errorMsg);
        }

    } catch(Exception e) {
        out.println("Exception in updateSellerStatus.jsp: " + e.getMessage());
    } finally {
        try { if(rs != null) rs.close(); } catch(Exception ex) {}
        try { if(ps != null) ps.close(); } catch(Exception ex) {}
        try { if(con != null) con.close(); } catch(Exception ex) {}
    }
%>