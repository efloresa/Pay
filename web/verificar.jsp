


<%@page import="java.lang.String"%>
<%@page import="Payments.*"%>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="java.text.SimpleDateFormat"%>



<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 
<%@ page contentType="text/html; charset=UTF-8"%>



<%
    
    String ids = request.getParameter("id");
    String retorno = request.getParameter("resourcePath");
 /*   String usuario = Algoritmo.decryptUsuario(request.getParameter("psUsuario"));
    String terminal = Algoritmo.decryptIP(request.getParameter("psUsuario"));
    String host = Algoritmo.decryptHost(request.getParameter("psUsuario"));  
*/
%>
<!DOCTYPE html>
<html>
   <head> 
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8"> 
   </head> 
    <%
            String GSDATASOURCE = "jdbc/AXISVTWEB";
            //Conexion g_conexion2 = new Conexion(pageContext.getServletContext(), (String) session.getAttribute("ls_ambiente"));
            PagosAxis ghj = new PagosAxis();
            try {                   
               // ServletContext sc = pageContext.getServletContext();

               	int intError = 0;
                String respuesta="";
                String respuesta2="";
                String respuesta3="";
                String respuesta4="";
                //int posicion=0;
                // out.println(ids);
                 //out.println("-------");
                // out.println(retorno);
                 
                Logic lo = new Logic();
                respuesta= lo.requestc(ids);
                //out.println(respuesta);
                String[] palabras = respuesta.split("\"code\":\"");          
                //posicion = palabras.length;
                respuesta2= palabras[palabras.length-1].substring(0, 11).trim();
           
                //out.println("-------");
                //out.println(respuesta2);
                 
                if (respuesta2.trim().equals("000.000.000") || respuesta2.trim().equals("000.100.112"))
                { 
	            //out.println( "Ingreso");
                    String[] palabras4 = respuesta.split("\"id\":\"");    
                    respuesta4= palabras4[palabras4.length-1].substring(0, 40).trim();
                    //out.println(respuesta4 + "---");
                    ids= respuesta4.substring(0, respuesta4.indexOf("\"")-1);
					
                    //out.println(ids + "---");
                     
                    String[] palabras2 = respuesta.split("\"AuthCode\":\"");
                    //out.println(palabras2[palabras2.length-1]);
                    respuesta3= palabras2[palabras2.length-1].substring(0, 30).trim();
                    retorno = respuesta3.substring(0, respuesta3.indexOf("\"")-1);
                    
                     //out.println("-1");
                     //out.println("----"+ retorno +"----");
                     Date myDate =  new Date();
                     Correo cor= new Correo();

                      String []valor2 = new String[11];
                      String []valor = new String[10];
                      valor = (String[]) session.getAttribute("ps_datospag");
                      
                      String recibido="";
                      String val1="";
                      
                      try{
                          valor2[0] = new SimpleDateFormat("dd/MM/yyyy").format(myDate);
                       } 
                       catch(Exception ef) {}
                      
                      if (!valor[0].equals("0.00"))
                      {
                         ghj.registralog(retorno, valor[2], "***",valor[5],valor[8],"", valor[0],GSDATASOURCE);
                      }
                      
                      if (!valor[1].equals("0.00"))
                      {
                           ghj.registralog(retorno, valor[2], "***",valor[5],valor[8],"", valor[1],GSDATASOURCE);
                      }
                                             
                      if (!valor[0].equals("0.00"))
                      { 
                         try{
                                Float tmp= Float.parseFloat(valor[0].replace(",","."));
                                String monto = String.format("%.02f", tmp); 
                                monto= monto.toString().replace(",", ".");
                                String val= monto.replace(".", "");
                             
                                String tramites = ghj.registrapago_consul(valor[2] , GSDATASOURCE);
                                String[] parts = tramites.split("-");
                                for(int i=0; i<parts.length;i++)
                                {
                                  recibido =  ghj.registrapagoc(valor[4], val, retorno,  valor2[0], parts[i],GSDATASOURCE,ids);
                                  recibido = recibido + '-'+ valor[4] + '-'+ val+ '-'+ retorno + '-'+valor2[0] + '-'+parts[i]+'-'+ids;
                                }
                           
                                  ghj.registralog(retorno, valor[2], "***",valor[5],valor[8],recibido, valor[0],GSDATASOURCE);
                          }catch(Exception f)
                          {
                          }
                          // out.println("-2");
                          valor2[0] = new SimpleDateFormat("dd/MM/yyyy").format(myDate); //convenios          
                          valor2[1] = ids; //idtramite
                          valor2[2] = valor[5]; //Apellidos
                          valor2[3] = valor[4]; //cedula
                          valor2[4] = valor[2]; //tramite
                          valor2[5] = valor[0]; //valor
                          valor2[6] = "Convenios";
                          valor2[7] = valor[7]; //ide de pagina
                          valor2[8] =  retorno;
                          valor2[9] = recibido; //recibo
                          valor2[10] = valor[8]; //correo de pagina
                          try{
                             cor.sendEmail(valor2);
                          }catch(Exception f)
                          {
                          }
                          //out.println(cor.sendEmail(valor2));
                      
                      }

                       if (!valor[1].equals("0.00"))
                        { 
                           try{
                                    Float tmp= Float.parseFloat(valor[1].replace(",","."));
                                    String monto = String.format("%.02f", tmp); 
                                    monto= monto.toString().replace(",", ".");
                                    String val= monto.replace(".", "");
                                recibido =  ghj.registrapagot(valor[4], val, retorno,  valor2[0], valor[2],GSDATASOURCE,ids);
                                recibido = recibido + '-'+ valor[4] + '-'+ val+ '-'+ retorno + '-'+valor2[0] + '-'+valor[2] +'-'+ids;
                                
                                ghj.registralog(retorno, valor[2], "***",valor[5],valor[8],recibido, valor[1],GSDATASOURCE);
                          }catch(Exception f)
                          {
                          }
                          //out.println("-3");
                          valor2[0] = new SimpleDateFormat("dd/MM/yyyy").format(myDate); //convenios          
                          valor2[1] = ids; //idtramite
                          valor2[2] = valor[5]; //Apellidos
                          valor2[3] = valor[4]; //cedula
                          valor2[4] = valor[2]; //tramite
                          valor2[5] = valor[1];
                          valor2[6] = "Multas";
                          valor2[7] = valor[7]; 
                          valor2[8] =  retorno;
                          valor2[9] = recibido; //recibo
                          valor2[10] = valor[8];
                          try{
                          cor.sendEmail(valor2);
                          }catch(Exception f)
                          {
                          }
                          //out.println(cor.sendEmail(valor2));
                      }
                       
                        //ghj.cerrar();
                        response.sendRedirect("https://consultas.atm.gob.ec/SVT/paginas/exito.jsp");
						//https://10.9.30.164:7002/SVT/paginas/exito.jsp
                        return;
                        
                } 
                else
                {
                        session.setAttribute("ps_error", respuesta);
                        response.sendRedirect("https://consultas.atm.gob.ec/SVT/paginas/error.jsp");
                        return;
                }           
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error2:" + e.getMessage());
				response.sendRedirect("https://consultas.atm.gob.ec/SVT/paginas/error.jsp");
                return;
            }
        %>
    <body>

    </body>
</html>

