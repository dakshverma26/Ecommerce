<%@ page import="java.sql.*, java.util.*, Product.*" %>
<%@ page contentType="text/plain;charset=UTF-8" %>
<%
    // ✅ Check session
    session = request.getSession(false);
    if(session == null || session.getAttribute("Customer_name") == null){
        out.println("Error: Session expired");
        return;
    }

    String customerEmail = (String) session.getAttribute("Customer_name");
    ArrayList<Product> orderList = (ArrayList<Product>) session.getAttribute("orderList");

    if(orderList == null || orderList.isEmpty()){
        out.println("Error: No items in cart to process!");
        return;
    }

    String idStr = request.getParameter("id");
    if(idStr == null){
        out.println("Error: Missing admin confirmation ID");
        return;
    }

    int requestId = Integer.parseInt(idStr);

    Connection con = null;
    PreparedStatement psQty = null;
    PreparedStatement psRevenue = null;
    PreparedStatement psUpdateStatus = null;

    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
            "root","root"
        );

        // ✅ Prepare revenue update statement once
        psRevenue = con.prepareStatement(
            "UPDATE sregister SET total_revenue = total_revenue + ? WHERE Email_id = ?"
        );

        // Loop through each product in cart
        for(Product p : orderList){
            if(p.getSelect() && p.getQuantitySelected() > 0){

                int qtySelected = p.getQuantitySelected();
                int price = p.getPrice();

                // Convert productId safely
                String productIdStr = p.getProductId().replace(p.getTableName(),"").trim();
                int productId = Integer.parseInt(productIdStr);

                String sellerTable = p.getTableName(); // seller_<email>

                // ✅ Update seller table quantity safely using backticks
                String updateQtyQuery = "UPDATE `" + sellerTable + "` SET Quantity = Quantity - ? WHERE id = ?";
                psQty = con.prepareStatement(updateQtyQuery);
                psQty.setInt(1, qtySelected);
                psQty.setInt(2, productId);
                int rowsAffected = psQty.executeUpdate();
                psQty.close();

                if(rowsAffected == 0){
                    throw new Exception("Error: No rows updated for product ID " + productId + " in table " + sellerTable);
                }

                // ✅ Update seller revenue
                String sellerEmail = sellerTable.replace("seller_", "");
                psRevenue.setInt(1, price * qtySelected);
                psRevenue.setString(2, sellerEmail);
                psRevenue.executeUpdate();
            }
        }

        psRevenue.close();

        // ✅ Mark admin confirmation as Seller_status_Update = 'Updated'
        psUpdateStatus = con.prepareStatement(
            "UPDATE admin_confirmations SET Seller_status_Update='Updated' WHERE id=?"
        );
        psUpdateStatus.setInt(1, requestId);
        psUpdateStatus.executeUpdate();
        psUpdateStatus.close();

        // ✅ Clear cart session
        session.removeAttribute("orderList");

        out.print("Success: Seller tables updated successfully");

    } catch(Exception e){
        out.print("Error in ProcessOrder.jsp: " + e.getMessage());
    } finally {
        try{ if(psQty != null) psQty.close(); } catch(Exception ex){}
        try{ if(psRevenue != null) psRevenue.close(); } catch(Exception ex){}
        try{ if(psUpdateStatus != null) psUpdateStatus.close(); } catch(Exception ex){}
        try{ if(con != null) con.close(); } catch(Exception ex){}
    }
%>
