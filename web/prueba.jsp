<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page contentType="text/html;charset=windows-1252"%>
<%@ page import="turneroweb.*" %>


<%@page import="Payments.*"%>
<%@page import="turneroweb.*"%>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 


 
 <html>          
    <head>
	<%

    String ls_ambiente = "";
    String ls_pasoAcivo = "";
    String ls_tramite = "";
    String ls_tramitePagado = "";
    String ls_sqlTramitePagado = "";
    String ls_ingresa = "";
	String ls_token = "";

	
	try{
		//ls_token = (String) request.getParameter("token");
                ls_token="AWz9J5PW30o";
		if(ls_token =="")
		{ 
	      response.sendRedirect("https://www.atm.gob.ec/");
		    return;
	    }
		if(ls_token == null)
		{ 
	      response.sendRedirect("https://www.atm.gob.ec/");
		    return;
	    }
		
		SToken a = new SToken();       
        List<String> listStrings = new ArrayList<String>();        
        String clave="Blowfish";
   	    String ids = a.decrypt(ls_token);
            
        Conexion g_conexion2 = new Conexion(pageContext.getServletContext(), "PRODUCCION");
        PagosAxis2 ghj = new PagosAxis2(g_conexion2);
        listStrings = ghj.getValorTok(ids, "jdbc/AXISVTWEB");
        session.setAttribute("ps_usuario", listStrings);
		out.println(listStrings.get(0));
		out.println(listStrings.get(1));
		out.println(listStrings.get(2));
        g_conexion2.close();
		//ghj.setdeleteTok(ids, "jdbc/AXISVTWEB");
		
	}catch(Exception ex)
	{
      //  response.sendRedirect("https://www.atm.gob.ec/");
	  //   return;
	}
 %> 
	
	    </head> 
</html>