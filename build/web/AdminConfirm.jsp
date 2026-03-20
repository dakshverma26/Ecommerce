<%@ page import="java.sql.*" %>
<html>
<body>
<h2>Admin Confirmation Panel</h2>

<table border="1" cellpadding="10">
<tr>
    <th>ID</th>
    <th>Email</th>
    <th>Message</th>
    <th>Order Data</th>
    <th>Admin Status</th>
    <th>Seller Update Status</th>
    <th>Created At</th>
</tr>

<%
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
    "root","root"
);

Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM admin_confirmations ORDER BY id DESC");

while(rs.next()) {
    int id = rs.getInt("id");
    String adminStatus = rs.getString("status");
    String sellerStatus = rs.getString("Seller_status_Update");
%>

<tr>
    <td><%= id %></td>
    <td><%= rs.getString("customer_email") %></td>
    <td><%= rs.getString("message") %></td>
    <td><%= rs.getString("order_data") %></td>

    <!-- ADMIN STATUS COLUMN -->
    <td>
        <% if(adminStatus.equals("Pending")) { %>
            <form action="updateAdminStatus.jsp" method="post">
                <input type="hidden" name="id" value="<%= id %>">
                <select name="adminStatus">
                    <option value="Approved">Approve</option>
                    <option value="Declined">Decline</option>
                </select>
                <button type="submit">Update</button>
            </form>
        <% } else if(adminStatus.equals("Approved")) { %>
            ? Approved
        <% } else { %>
            ? Declined
        <% } %>
    </td>

    <!-- SELLER STATUS COLUMN -->
    <td>
        <% 
        // Agar seller already approved ? dropdown disable
        if(sellerStatus.equals("Approved")) { 
        %>
            ? Approved
        <% 
        } else if(sellerStatus.equals("Declined")) { 
        %>
            ? Declined
        <% 
        } else if(sellerStatus.equals("Error")) { 
        %>
            <span style="color:red;">Error in processing</span>
        <% 
        } else if(adminStatus.equals("Pending")) { 
        %>
            <form action="updateSellerStatus.jsp" method="post">
                <input type="hidden" name="id" value="<%= id %>">
                <select name="sellerStatus">
                    <option value="Approved">Approve</option>
                    <option value="Declined">Decline</option>
                </select>
                <button type="submit">Update</button>
            </form>
        <% 
        } else { 
            // Admin already approved but seller not yet ? disable seller
        %>
            <span style="color:gray;">Waiting for seller processing</span>
        <% } %>
    </td>

    <td><%= rs.getString("created_at") %></td>
</tr>

<%
}
con.close();
%>

</table>
</body>
</html>
