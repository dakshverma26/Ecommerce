<%@ page import="java.sql.*, java.util.*, Product.*" %>
<%@ page contentType="text/plain;charset=UTF-8" %>
<%
    String email = request.getParameter("email");
    String message = request.getParameter("message");

    if(email == null || message == null) {
        out.print("Missing");
        return;
    }

    // get orderList from session
    ArrayList list = (ArrayList) session.getAttribute("orderList");
    if(list == null){
        out.print("NoList");
        return;
    }

    StringBuilder sb = new StringBuilder();
    for(int i=0; i<list.size(); i++){
        Product p = (Product) list.get(i);
        if(p.getSelect() && p.getQuantitySelected() > 0) {
            sb.append(p.getTableName()).append(",");
            sb.append(p.getProductId()).append(",");
            sb.append(p.getQuantitySelected()).append(",");
            sb.append(p.getPrice()).append(";");
        }
    }
    String orderEncoded = sb.toString();

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root", "root"
        );

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO admin_confirmations (customer_email, message, order_data, status, Seller_status_Update) " +
            "VALUES (?, ?, ?, 'Pending', 'Not Updated')"
        );

        ps.setString(1, email);
        ps.setString(2, message);
        ps.setString(3, orderEncoded);
        ps.executeUpdate();

        ps.close();
        con.close();

        out.print("Inserted");
    } catch(Exception e) {
        out.print("Error: " + e.getMessage());
    }
%>
