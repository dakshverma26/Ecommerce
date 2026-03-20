<%@ page import="java.sql.*, java.util.*, Product.*" %>
<%@ page contentType="text/plain;charset=UTF-8" %>

<%
String idStr = request.getParameter("id");
if(idStr == null){
    out.print("Error: Missing request ID");
    return;
}
int requestId = Integer.parseInt(idStr);

try{
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
        "root","root"
    );

    // 1️⃣ Load order_data from DB
    String encodedOrder = null;
    PreparedStatement ps1 = con.prepareStatement(
        "SELECT order_data FROM admin_confirmations WHERE id=?"
    );
    ps1.setInt(1, requestId);
    ResultSet rs = ps1.executeQuery();

    if(rs.next()){
        encodedOrder = rs.getString("order_data");
    }
    rs.close(); ps1.close();

    if(encodedOrder == null || encodedOrder.length() == 0){
        out.print("Error: No order data found");
        con.close();
        return;
    }

    // 2️⃣ Split order_data
    String[] items = encodedOrder.split(";");

    for(int i=0; i<items.length; i++){
        if(items[i].trim().length() == 0) continue;

        String[] parts = items[i].split(",");
        String tableName = parts[0];
        int pid = Integer.parseInt(parts[1]);
        int qty = Integer.parseInt(parts[2]);
        int price = Integer.parseInt(parts[3]);

        // 3️⃣ Update seller product table
        PreparedStatement psQty = con.prepareStatement(
            "UPDATE " + tableName + " SET Quantity = Quantity - ? WHERE id=?"
        );
        psQty.setInt(1, qty);
        psQty.setInt(2, pid);
        psQty.executeUpdate();
        psQty.close();

        // 4️⃣ Update seller revenue
        String sellerEmail = tableName.replace("seller_", "");

        PreparedStatement psRev = con.prepareStatement(
            "UPDATE sregister SET total_revenue = total_revenue + ? WHERE Email_id=?"
        );
        psRev.setInt(1, price * qty);
        psRev.setString(2, sellerEmail);
        psRev.executeUpdate();
        psRev.close();
    }

    // 5️⃣ Mark seller update as completed
    PreparedStatement ps2 = con.prepareStatement(
        "UPDATE admin_confirmations SET Seller_status_Update='Updated' WHERE id=?"
    );
    ps2.setInt(1, requestId);
    ps2.executeUpdate();
    ps2.close();

    // 6️⃣ Destroy orderList in session
    session.removeAttribute("orderList");

    con.close();
    out.print("Success");

}catch(Exception e){
    out.print("Error: " + e.getMessage());
}
%>
