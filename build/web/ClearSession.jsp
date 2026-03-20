<%@ page contentType="text/plain;charset=UTF-8" %>
<%
    session = request.getSession(false);
    if(session != null){
        session.removeAttribute("orderList");
        
    }
    out.print("Session Cleared");
%>
