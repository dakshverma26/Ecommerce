<%@ page import="java.sql.*" %>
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

    PreparedStatement ps = con.prepareStatement(
        "UPDATE admin_confirmations SET status='Approved' WHERE id=?"
    );
    ps.setInt(1, requestId);
    ps.executeUpdate();
    ps.close();
    con.close();

    out.print("Success");

}catch(Exception e){
    out.print("Error: " + e.getMessage());
}
%>
