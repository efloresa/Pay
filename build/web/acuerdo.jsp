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


<!DOCTYPE html>

<html>
<head>
    <title>Acuerdo</title>
    <style>
        /* The container */
        .container {
            display: block;
            position: relative;
            padding-left: 35px;
            margin-bottom: 12px;
            cursor: pointer;
            font-size: 22px;
            -webkit-user-select: none;
            -moz-user-select: none;
            -ms-user-select: none;
            user-select: none;
        }

            /* Hide the browser's default checkbox */
            .container input {
                position: absolute;
                opacity: 0;
                cursor: pointer;
                height: 0;
                width: 0;
            }

        /* Create a custom checkbox */
        .checkmark {
            /*position: absolute;*/
            top: 0;
            left: 0;
            height: 25px;
            width: 25px;
            background-color: #eee;
        }

        /* On mouse-over, add a grey background color */
        .container:hover input ~ .checkmark {
            background-color: #ccc;
        }

        /* When the checkbox is checked, add a blue background */
        .container input:checked ~ .checkmark {
            background-color: #2196F3;
        }

        /* Create the checkmark/indicator (hidden when not checked) */
        .checkmark:after {
            content: "";
            /*position: absolute;*/
            display: none;
        }

        /* Show the checkmark when checked */
        .container input:checked ~ .checkmark:after {
            display: block;
        }

        /* Style the checkmark/indicator */
        .container .checkmark:after {
            left: 9px;
            top: 5px;
            width: 5px;
            height: 10px;
            border: solid white;
            border-width: 0 3px 3px 0;
            -webkit-transform: rotate(45deg);
            -ms-transform: rotate(45deg);
            transform: rotate(45deg);
        }

        .scroller {
            height: 400px;
            display: inline-block;
            width: 100%;
            overflow: auto;
        }
    </style>
    <script>
        function redireccionar2() {           
            <%
                    String p1 = request.getParameter("p1");
                    String p2 = request.getParameter("p2");
                    out.println("location.href=\"https://consultas.atm.gob.ec/SVT/paginas/checkout.jsp?"+"p1="+p1+"&p2="+p2 +"\"");
            %>           	
        }
    </script>
</head>
<body>
        <div>
            <table style="width: 100%">
                <tr>
                    <td align="center">
                        <table style="width: 80%" class="scroller">
                             <tbody>
                            <tr>
                                <td align="left">
                                    <div style="font-size: 20px; font-weight: bold; text-decoration: underline;">Políticas de Privacidad</div>
                                </td>
                            </tr>
                            <tr>
                                <td align="left">
                                    <div style="font-size: 14px">
                                        Reciba usted una cordial bienvenida a la página web de la Autoridad de Tránsito Municipal de Guayaquil, las transacciones que se ejecuten en nuestro sitio web se rigen bajo las políticas, términos y condiciones descritos en esta sección y por la legislación vigente en el Ecuador. A continuación, le explicamos nuestra política en la utilización y protección de los datos que registre en nuestro sitio web.
El uso de nuestros servicios y/o canales electrónicos de pagos por parte de cada usuario, implica la aceptación de esta política de privacidad; por lo que, al registrarse en nuestra página web usted acepta libre y voluntariamente el facilitar datos personales que se le puedan solicitar para acceder a nuestros servicios y/o canales electrónicos.  En caso de que no desee aceptar muestra política deberá abstenerse de utilizar este sitio web y/o sus servicios, puesto que al utilizarlos usted acepta nuestros términos y condiciones.  Cada usuario es responsable de revisar los cambios y/o actualizaciones que pudieran hacerse en nuestras políticas, términos y condiciones.    

Durante el registro en nuestro sitio web se establecerá el usuario y contraseña. El usuario registrado podrá cambiar la contraseña de acceso sujetándose al procedimiento establecido este sitio web. Es responsabilidad de cada usuario el uso personal de su contraseña y su entrega o divulgación a terceras personas no son de responsabilidad de la Autoridad de Tránsito Municipal de Guayaquil.

Nuestros servicios y/o canales electrónicos de pagos están disponibles para personas que tengan capacidad legal para contratar; por lo tanto, no podrán ser utilizados, entre otros, por menores de edad, personas inhabilitadas legalmente para contratar y personas que hayan incumplido nuestras políticas, términos y condiciones.
En caso de registrar información personal como su dirección, correo electrónico, teléfonos, entre otros, la misma no será revelada a terceros, a excepción de casos en que sea requerido por la ley u autoridad competente, y aquellos en que el usuario previamente haya autorizado su revelación. 
La seguridad de los datos personales de nuestros usuarios es de suma importancia para la Autoridad de Tránsito Municipal de Guayaquil, por lo que nuestro sitio web dispone de niveles de seguridad adecuados; sin embargo, los servicios electrónicos no son inquebrantables, por lo que recomendamos a nuestros usuarios que antes de salir de nuestro sitio web, cierren su sesión y posteriormente cierren la ventana del navegador a fin de proteger el acceso a sus datos personales.  
Es responsabilidad de cada usuario disponer de computadores y/o dispositivos libres de virus y/o softwares perjudiciales que atenten contra la privacidad de sus datos personales. La ATM no se responsabiliza por virus de computadoras, errores, fallas de conexión, demora en la operación, transmisión, falla del sistema en línea, etc.
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <td align="left">
                                 <br />
                                        <div style="font-size: 20px; font-weight: bold; text-decoration: underline;">Términos y Condiciones</div>
                                </td>
                            </tr>
                            <tr>
                                <td align="left">
                                    <div style="font-size: 14px">
                                        El uso de nuestros servicios y/o canales electrónicos de pagos por parte de cada usuario, implica la aceptación de la política de privacidad y de los términos y condiciones descritos en esta sección.
Los cupos de su tarjeta de crédito, autorización de su tarjeta crédito y demás relacionados a su tarjeta de crédito, no son de responsabilidad de la Autoridad de Tránsito Municipal de Guayaquil.
Los pagos serán diferidos hasta 24 meses con intereses.
El comprobante de ingreso a caja será remitido a la dirección de correo electrónico – email que registró cada usuario al momento de crear su nombre de usuario.
Las transacciones de pago exitosas no son anulables y/o reversibles. 

                                    </div>
                                </td>
                            </tr>
                                  </tbody>
                        </table>
                        <table style="width: 80%">
                            <tr>
                                <td align="center">
                                    <br />

                                    <div style="font-size: 18px; font-weight: bold;">
                                        Acepto las Condiciones &nbsp;&nbsp;
                                        <input id="Checkbox1" type="checkbox" class="checkmark" onchange="redireccionar2()" />
                                    </div>
                                </td>
                            </tr>
                            <tr>
                                <td align="left">
                                    <br />

                                    <div style="font-size: 14px; font-weight: bold;">
                                        <a href="https://consultas.atm.gob.ec/SVT/paginas/Principal.jsp"><- Regresar</a>
                                    </div>
                                </td>
                            </tr>
                        </table>
                    </td>
                </tr>
            </table>

        </div>
</body>
</html>

