<%-- 
    Document   : verificar
    Created on : 01/01/2019, 22:59:04
    Author     : cquinzo
--%>


<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 

<%
    /*
                   session.removeAttribute( "ps_datospag" );
                   response.sendRedirect("https://10.9.30.164:7002/SVT/paginas/Principal.jsp");
                   return;
*/
    
                   session.removeAttribute("ps_datospag" );
		   session.removeAttribute("ps_usuario" );
                   response.sendRedirect("https://www.atm.gob.ec/Show/ObtainYourTurn");
                   return;
%>
<!DOCTYPE html>
<html>
   <head> 
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
   </head> 
    <body>
 
    </body>
</html>
