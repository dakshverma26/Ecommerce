<%@ page import="java.sql.*, javax.servlet.http.*" %>
<%@ page contentType="text/plain;charset=UTF-8" %>

<%
     session = request.getSession(false);
    if(session == null || session.getAttribute("Customer_name") == null){
        out.print("Pending::NOSESSION");
        return;
    }

    String email = (String) session.getAttribute("Customer_name");

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.jdbc.Driver");  // old driver for java 1.4

         con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Seller?autoReconnect=true&useSSL=false","root","root");

        ps = con.prepareStatement(
            "SELECT status FROM admin_confirmations WHERE customer_email=? ORDER BY id DESC LIMIT 1"
        );
        ps.setString(1, email);
        rs = ps.executeQuery();

        String status = "Pending";
        if(rs.next()){
            String dbStatus = rs.getString("status");
            if(dbStatus != null){
                status = dbStatus;
            }
        }

        out.print(status + "::" + email);

    } catch(Exception e){
        out.print("Pending::ERROR");
        System.out.println("CHECKSTATUS ERROR: " + e.getMessage());
    } finally {
        try { if(rs != null) rs.close(); } catch(Exception e){}
        try { if(ps != null) ps.close(); } catch(Exception e){}
        try { if(con != null) con.close(); } catch(Exception e){}
    }
%>
