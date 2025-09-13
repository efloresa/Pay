<%-- 
    Document   : pay
    Created on : 01/01/2019, 18:03:46
    Author     : cquinzo
--%>

<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<%
    
    String ids = request.getParameter("ids");
 /*   String usuario = Algoritmo.decryptUsuario(request.getParameter("psUsuario"));
    String terminal = Algoritmo.decryptIP(request.getParameter("psUsuario"));
    String host = Algoritmo.decryptHost(request.getParameter("psUsuario"));  
*/
%>
<html>
    <head>
        <script src="https://code.jquery.com/jquery.js" type="text/javascript"></script>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <script>
              var wpwlOptions = {
                locale: "es",
                style: "card",
                labels: {cvv: "CVV", cardHolder: "Nombre(Igual que en la tarjeta)"}
                    onReady: function() {
                      var numberOfInstallmentsHtml = '<div class="wpwl-label wpwl-label-custom" style="display:inline-block">Meses a Diferir</div>' +
                        '<div class="wpwl-wrapper wpwl-wrapper-custom" style="display:inline-block">' +
                        '<select name="recurring.numberOfInstallments"><option value="3">3</option><option value="6">6</option><option value="9">9</option><option value="12">12</option><option value="18">18</option><option value="24">24</option></select>' +
                        '</div>'; 
                      $('form.wpwl-form-card').find('.wpwl-button').before(numberOfInstallmentsHtml);
                      $('.wpwl-label-cvv').html('Código de Seguridad');
                      var datafast= '<br/><br/><img src='+'"https://www.datafast.com.ec/images/verified.png" style='+'"display:block;margin:0 auto; width:100%;">';
                      $('form.wpwl-form-card').find('.wpwl-button').before(datafast);

                    }
              }
        </script>
        <%  String concat=  " <script src=\"https://oppwa.com/v1/paymentWidgets.js?checkoutId="+ids+"\"></script>";
            out.println(concat);
          
        %>     
     
        <style>
            body {background-color:#f6f6f5;}
        </style>
    </head>
    <body>
        <form action="https://consultas.atm.gob.ec/SVT/paginas/verificar.jsp" class="paymentWidgets" data-brands="VISA MASTER AMEX" >
        <!--<form action="https://10.9.30.164:7002" class="paymentWidgets" data-brands="VISA MASTER AMEX" >-->
      
        </form>
    </body>
</html>
