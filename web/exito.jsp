<%-- 
    Document   : verificar
    Created on : 01/01/2019, 22:59:04
    Author     : cquinzo
--%>

<%@page import="Payments.Logic"%>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="Payments.Correo"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>


<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 

<%
   String []valor = new String[10];    
   valor = (String[]) session.getAttribute("ps_datospag");
   String exito = (String) session.getAttribute("ps_error");
   session.removeAttribute( "ps_exito" );
%>


<!DOCTYPE html>
<html>
   <head> 
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
   </head> 
    <body>
    <div>
            <br />
            <br />
            <div style="font-size: 16px; font-weight: bold">PAGO REALIZADO</div>
            <br />
            <img src="../imagenes/exito.png" style="width: 400px" />
            <br />
            <br />
            <div style="font-size: 14px; font-weight: bold">
                Su transacción a sido realizada de manera exitosa, el comprobante electrónico fue enviado al correo: &nbsp;   <%out.println( valor[8] );%>  
            </div>
             <%
                out.println(exito);
             %>
            <br />
            <br />
            <div>
                <table style="width: 100%">
                    <tr>
                        <td align="center">
                            <table>
                                <tr>
                                    <td colspan="2" align="center">
                                        <br />
                                        <br />
                                        <a href="https://consultas.atm.gob.ec/SVT/paginas/redireccion.jsp">Cerrar Sesión : &nbsp;   <%out.println( valor[7] );%>  </a>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </div>

        </div>
    </body>
</html>
