<%-- 
    Document   : verificar
    Created on : 01/01/2019, 22:59:04
    Author     : cquinzo
--%>

<%@page import="Payments.*"%>
<%@page import="turneroweb.*" %>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>


<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="turneroweb.*" %>

<%
          Float tmp= Float.parseFloat("19.26".replace(",","."));
         String monto = String.format("%.02f", tmp); 
                                    monto= monto.toString().replace(",", ".");
                                    String val= monto.replace(".", "");

  out.print(monto);
%>
<!DOCTYPE html>
<html>
   <head> 
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
   </head> 
    <body>
 
    </body>
</html>
