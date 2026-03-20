/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Product;
import java.sql.*;
/**
 *
 * @author DAKSH
 */
public class OrderProcessor 
{
    
    public static String processOrder(String orderData)
    {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        boolean success = true;
        String errorMsg = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/seller?autoReconnect=true&useSSL=false",
                "root", "root"
            );

            if(orderData == null || orderData.trim().length() == 0){
                return "Error: No order data";
            }

            String[] items = orderData.split(";");
            for(int i=0; i<items.length; i++){
                if(items[i].trim().length() == 0) continue;

                String[] parts = items[i].split(",");
                if(parts.length < 4) continue;

                String tableName = parts[0].trim();
                String fullProductId = parts[1].trim();
                int productId = Integer.parseInt(fullProductId.replace(tableName, ""));
                int qty = Integer.parseInt(parts[2].trim());
                int price = Integer.parseInt(parts[3].trim());

                // Update product quantity
                ps = con.prepareStatement("UPDATE " + tableName + " SET Quantity = Quantity - ? WHERE id=?");
                ps.setInt(1, qty);
                ps.setInt(2, productId);
                int updated = ps.executeUpdate();
                ps.close();

                if(updated == 0){
                    return "Product ID " + productId + " not updated in table " + tableName;
                }

                // Update seller revenue
                String sellerEmail = tableName.replace("seller_", "");
                ps = con.prepareStatement("UPDATE sregister SET total_revenue = total_revenue + ? WHERE Email_id=?");
                ps.setInt(1, qty * price);
                ps.setString(2, sellerEmail);
                ps.executeUpdate();
                ps.close();
            }

        } catch(Exception e){
            return "Exception: " + e.getMessage();
        } finally {
            try{ if(rs != null) rs.close(); } catch(Exception ex){}
            try{ if(ps != null) ps.close(); } catch(Exception ex){}
            try{ if(con != null) con.close(); } catch(Exception ex){}
        }

        return "Success";
    }
    
}
