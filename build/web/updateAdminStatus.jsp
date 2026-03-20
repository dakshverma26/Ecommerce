<%@ page import="java.sql.*" %>
<%@ page contentType="text/plain;charset=UTF-8" %>
<%
    // 1️⃣ Get parameters from admin panel
    String idStr = request.getParameter("id");
    String adminStatusParam = request.getParameter("adminStatus"); // "Approved" or "Declined"

    if(idStr == null || adminStatusParam == null){
        out.print("Error: Missing parameters");
        return;
    }

    int requestId = 0;
    try {
        requestId = Integer.parseInt(idStr);
    } catch(Exception e){
        out.print("Error: Invalid request ID");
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

        // 2️⃣ Load current seller and admin status
        ps = con.prepareStatement(
            "SELECT Seller_status_Update, status FROM admin_confirmations WHERE id=?"
        );
        ps.setInt(1, requestId);
        rs = ps.executeQuery();

        String sellerStatus = "Pending";
        String currentAdminStatus = "Pending";

        if(rs.next()){
            sellerStatus = rs.getString("Seller_status_Update");
            currentAdminStatus = rs.getString("status");
        }
        rs.close();
        ps.close();

        // 3️⃣ Handle Declined case
        if(adminStatusParam.equals("Declined")){
            ps = con.prepareStatement(
                "UPDATE admin_confirmations SET status='Declined' WHERE id=?"
            );
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();

            response.sendRedirect("adminConfirm.jsp");
            return;
        }

        // 4️⃣ Handle Approve case
        if(adminStatusParam.equals("Approved")){

            if(!"Approved".equals(sellerStatus)){
                // Seller has not approved yet → cannot approve admin
                out.print("Error: Cannot approve admin status until seller approves order.");
                return;
            }

            ps = con.prepareStatement(
                "UPDATE admin_confirmations SET status='Approved' WHERE id=?"
            );
            ps.setInt(1, requestId);
            ps.executeUpdate();
            ps.close();

            // ✅ Redirect to admin confirmation page
            response.sendRedirect("AdminConfirm.jsp");
            return;
        }

        // 5️⃣ Invalid adminStatus
        out.print("Error: Invalid adminStatus value");

    } catch(Exception e){
        out.print("Exception in updateAdminStatus.jsp: " + e.getMessage());
    } finally {
        try{ if(rs != null) rs.close(); } catch(Exception ex){}
        try{ if(ps != null) ps.close(); } catch(Exception ex){}
        try{ if(con != null) con.close(); } catch(Exception ex){}
    }
%>
