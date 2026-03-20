<%@ page import="java.sql.*, java.util.*, Product.*" %>
<%@ page contentType="text/plain;charset=UTF-8" %>

<%
String idStr = request.getParameter("id");
if(idStr == null){
    out.print("Error: No ID given");
    return;
}

int requestId = Integer.parseInt(idStr);

try{
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(
      "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
      "root","root"
    );

    // 1️⃣ Get order_data + customer email
    PreparedStatement ps = con.prepareStatement(
        "SELECT customer_email, order_data FROM admin_confirmations WHERE id=?"
    );
    ps.setInt(1, requestId);
    ResultSet rs = ps.executeQuery();

    String email = null;
    String orderData = null;

    if(rs.next()){
        email = rs.getString("customer_email");
        orderData = rs.getString("order_data");
    }
    rs.close();
    ps.close();

    if(orderData == null || orderData.trim().equals("")){
        out.print("Error: No order data found");
        con.close();
        return;
    }

    // 2️⃣ Convert order_data back into product items
    String[] items = orderData.split(";");

    for(int i=0; i<items.length; i++){
        if(items[i].trim().equals("")) continue;

        String[] data = items[i].split(",");

        String tableName = data[0];
        int productId   = Integer.parseInt(data[1]);
        int qty         = Integer.parseInt(data[2]);
        int price       = Integer.parseInt(data[3]);

        // update quantity
        PreparedStatement psQty = con.prepareStatement(
          "UPDATE `" + tableName + "` SET Quantity = Quantity - ? WHERE id=?"
        );
        psQty.setInt(1, qty);
        psQty.setInt(2, productId);
        psQty.executeUpdate();
        psQty.close();

        // update seller revenue
        String sellerEmail = tableName.replace("seller_","");
        PreparedStatement psRev = con.prepareStatement(
          "UPDATE sregister SET total_revenue = total_revenue + ? WHERE Email_id=?"
        );
        psRev.setInt(1, qty * price);
        psRev.setString(2, sellerEmail);
        psRev.executeUpdate();
        psRev.close();
    }

    // 3️⃣ Update confirmation status
    PreparedStatement ps2 = con.prepareStatement(
      "UPDATE admin_confirmations SET status='Approved', Seller_status_Update='Updated' WHERE id=?"
    );
    ps2.setInt(1, requestId);
    ps2.executeUpdate();
    ps2.close();

    con.close();
    out.print("Success");

}catch(Exception e){
    out.print("Error: "+e.getMessage());
}
%>
