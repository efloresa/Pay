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
   String error = (String) session.getAttribute("ps_error");
   session.removeAttribute( "ps_error" );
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
            <div style="font-size: 16px; font-weight: bold">PAGO NO COMPLETADO</div>
            <br />
            <img src="../imagenes/error.png" style="width: 400px" />
            <br />
            <br />
            <div style="font-size: 14px; font-weight: bold">
                Lo sentimos, su pago no se ha completado. Compruebe que su tarjeta es operativa y que los digitos son introducidos correctamente. Para reintentar el pago haga click en el siguiente enlace: 
            </div>
            <br />
            <%
                out.println(error);
             %>
            <br />
            <br />
            <div>
                <table style="width: 100%">
                    <tr>
                        <td align="center">
                            <table>
                                <tr>
                                    <td>
                                        <img src="../imagenes/carro.png" />
                                    </td>
                                    <td>
                                        <a href="https://consultas.atm.gob.ec/SVT/paginas/Principal.jsp">Intentar de nuevo el Pedido</a>
                                    </td>
                                </tr>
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
