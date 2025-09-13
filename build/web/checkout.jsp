
<%@page import="java.lang.String"%>
<%@page import="Payments.Logic"%>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>


<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 

<%
    
    String p1 = request.getParameter("p1");
    String p2 = request.getParameter("p2");
    
 /*   String usuario = Algoritmo.decryptUsuario(request.getParameter("psUsuario"));
    String terminal = Algoritmo.decryptIP(request.getParameter("psUsuario"));
    String host = Algoritmo.decryptHost(request.getParameter("psUsuario"));  
*/
 

   String []valor = new String[10];
   String []valor2 = new String[10];
   /*  
   session.removeAttribute( "ps_datospag" );

   valor[0] = "7.00"; //convenios  valor[0] = "37.50"; 7.00
   valor[1] = "5.00"; //tramites  5.00
   valor[2] = "1001"; //idtramite 
   valor[3] = "CED";
   valor[4] = "0913376588";
   valor[5] = "Paul2 Javier2 Alvarez2";
   valor[6] = "0920481439";
   valor[7] = "IDT005";
   valor[8] = "mba.paul.alvarez@gmail.com";
   valor[9] = "GRW8274";

   session.setAttribute("ps_datospag", valor);
   */
    valor = (String[]) session.getAttribute("ps_datospag");
   if (p1=="0")
   {
     valor[0]= "0.00";
   }
    if (p2=="0")
   {
     valor[1]= "0.00";
   }   
   valor = (String[]) session.getAttribute("ps_datospag");
%>

<html>
        <%
            try {                
                
                
                
               // ServletContext sc = pageContext.getServletContext();
             java.lang.System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
               	int intError = 0;
                //int posicion=0;

               /*
                out.println(valor[0]);
                out.println(valor[1]);
                out.println(valor[2]);
                out.println(valor[3]);
                out.println(valor[4]);
                out.println(valor[5]);
                out.println(valor[6]);
                out.println(valor[7]);
				*/

            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error2:" + e.getMessage());
                  out.println("Error2:" + e.getMessage());
            }
        %>
        
          <%
            try {                
                Logic lo = new Logic();
                String ids="";
	        String strError="";
                String respuesta= lo.request(valor[0],valor[1],valor[2],valor[9], valor[8],valor[4],valor[5],valor[6],valor[7]);
                out.println(respuesta);
                String[] palabras = respuesta.split("\"id\":\"");
                ids= palabras[palabras.length-1].substring(0, palabras[palabras.length-1].length()-2);
                out.println(ids);

                response.sendRedirect("pay.jsp?ids=" + ids.toString());
                return;
            } catch (Exception e) {
                //e.printStackTrace();
                //System.out.println("Error2:" + e.getMessage());
                response.sendRedirect("Principal.jsp");
                return;
				  
            }
        %>
    <body>

    </body>

</html>

