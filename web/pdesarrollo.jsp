<%-- 
    Document   : verificar
    Created on : 01/01/2019, 22:59:04
    Author     : cquinzo
--%>

<%@page import="Payments.*"%>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="java.text.SimpleDateFormat"%>



<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 
<%@ page contentType="text/html; charset=UTF-8"%>


<%
        String GSDATASOURCE = "jdbc/AXISVTWEB";
            //Conexion g_conexion2 = new Conexion(pageContext.getServletContext(), (String) session.getAttribute("ls_ambiente"));
        PagosAxis ghj = new PagosAxis();

               Float tmp= Float.parseFloat("19.26");
                                    String monto = String.format("%.02f", tmp); 
                                    monto= monto.toString().replace(",", ".");
                                    String val= monto.replace(".", "");
                               String  recibido =  ghj.registrapagot("0913267787", val, "11664",  "24/01/2019", "6460302",GSDATASOURCE);
                               out.println(recibido);

%>
<!DOCTYPE html>
<html>
   <head> 
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
   </head> 
    <body>
 
    </body>
</html>
