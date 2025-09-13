<%-- 
    Document   : pay
    Created on : 01/01/2019, 18:03:46
    Author     : cquinzo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<%
    
    String ids = request.getParameter("id");
    String resources = request.getParameter("resourcePath");
    out.println(ids);
    out.println(resources);
 /*   String usuario = Algoritmo.decryptUsuario(request.getParameter("psUsuario"));
    String terminal = Algoritmo.decryptIP(request.getParameter("psUsuario"));
    String host = Algoritmo.decryptHost(request.getParameter("psUsuario"));  
*/
%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

     <!-- 
 http://200.110.90.78:82/Pay/payr.jsp?id=018BF6C6C61312CF230B68DDEF497ECA.uat01-vm-tx02&resourcePath=%2Fv1%2Fcheckouts%2F018BF6C6C61312CF230B68DDEF497ECA.uat01-vm-tx02%2Fpayment
 http://200.110.90.78:82/Pay/payr.jsp?id=32C1AB6B79804D9D7EF604A389A87B03.uat01-vm-tx02&resourcePath=%2Fv1%2Fcheckouts%2F32C1AB6B79804D9D7EF604A389A87B03.uat01-vm-tx02%2Fpayment
     
     -->
     </head>
    <body>
        <title>JSP Page</title>
        <%  
            out.println("TRANSACCION REALIZADA");
          
        %>
    </body>
</html>
