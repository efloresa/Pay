/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package turneroweb;



import java.io.File;
import java.io.FileInputStream;
import java.math.RoundingMode;
import java.net.URL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletContext;
//import org.apache.soap.encoding.soapenc.Base64;


public class PagosAxis2 {
    
    private Conexion g_conexion;
  
    public String gs_error;
    
    private String gs_sql;
    
    private String gs_valorDefectoCombo;
    private String gs_tuno;
    
 
    
    private String ls_dataSoucer;
    public boolean gb_dataFound;
    
    private String gs_usuarioConectado = "AXISANT";
    
    private String gs_oficina;
    private String gs_ambiente;
    
    
    public String gs_tipoIdent;
    public String gs_identificacion;
    public String gs_nombreCompleto;
    public String gs_infraestrutctura;
    public String gs_idTurno;
    public String gs_idTramite;
    public String gs_idTramiteActualiza;
    public String gs_proceso;
    public String gs_secuencia;
    public String gs_servicio;
    public String gs_nombres;
    public String gs_apellido1;
    public String gs_apellido2;
    public String gs_empresa;
    public String gs_codigo_error;
    public String gs_factura_multa;
    
    private String gs_parametro1; 
    private String gs_parametro2; 
    private String gs_parametro3; 
    private String gs_parametro4; 
    private String gs_parametro5; 
    private String gs_parametro6; 
    private String gs_parametro7; 
    private String gs_parametro8; 
    private String gs_parametro9;
    private String gs_parametro10;
    private String gs_parametro11; 
    private String gs_parametro12; 
    private String gs_parametro13; 
    private String gs_parametro14; 
    private String gs_parametro15; 
    private String gs_parametro16; 
    private String gs_parametro17; 
    private String gs_parametro18; 
    private String gs_parametro19;
    private String gs_parametro20;
    private String gs_parametro21;
    
    private String gs_motivo;
    private String gs_idCola;
    private String gs_idArea;
    
    private String gs_ipModulo;
    
    
   public PagosAxis2(com.yoveri.conexion.Conexion p_conn,ServletContext po_pageContex,String ps_ambiente){
        
        if(p_conn == null){
            System.out.println("Conexion es nula");
        }
        
        this.g_conexion = new Conexion(p_conn,po_pageContex,ps_ambiente);
        
        init();
    }

    
   public PagosAxis2(Conexion p_conexion){
        
        if(p_conexion == null){
            System.out.println("Conexion es nula");
        }
        
        this.g_conexion = p_conexion;
        init();
    }
    
    public String getError(){
        return gs_error;
    }
    
    public boolean dataFound(){
        return  gb_dataFound;
    }
    
    public void init(){
        setNULLParamentros();
        String ls_paso = "1";
        gs_error = "OK";
        gb_dataFound = false;
        
    }
    


    
    
    public void cerrar(PreparedStatement p_prstm){
        try{
            if(p_prstm != null){
                p_prstm.close();
            } 
           
            
        }catch(Exception ex){
            gs_error = ex.toString() + " + Conexion.cerrar";
        }
    }
   
        
    
    
    private java.sql.PreparedStatement validaParametros(java.sql.PreparedStatement po_prstm){
        try{
            //System.out.println("gs_parametro1="+gs_parametro1);
            if(gs_parametro1.length() > 0){
                if(gs_parametro1.equals("****")){
                    po_prstm.setString(1, "");
                }else{
                    po_prstm.setString(1, gs_parametro1); 
                    //System.out.println("gs_parametro1="+gs_parametro1);
                }
            }
            
            if(gs_parametro2.length() > 0){
                if(gs_parametro2.equals("****")){
                    po_prstm.setString(2, "");
                }else{
                    po_prstm.setString(2, gs_parametro2);
                    //System.out.println("gs_parametro2="+gs_parametro2);
                }
            }
            if(gs_parametro3.length() > 0){
                if(gs_parametro3.equals("****")){
                    po_prstm.setString(3, "");
                }else{
                    po_prstm.setString(3, gs_parametro3); 
                }
            }
            if(gs_parametro4.length() > 0){
                if(gs_parametro4.equals("****")){
                    po_prstm.setString(4, "");
                }else{
                    po_prstm.setString(4, gs_parametro4); 
                }
            }
            if(gs_parametro5.length() > 0){
                if(gs_parametro5.equals("****")){
                    po_prstm.setString(5, "");
                }else{
                    po_prstm.setString(5, gs_parametro5); 
                }
            }
            if(gs_parametro6.length() > 0){
                if(gs_parametro6.equals("****")){
                    po_prstm.setString(6, "");
                }else{
                    po_prstm.setString(6, gs_parametro6); 
                }
            }
            if(gs_parametro7.length() > 0){
                if(gs_parametro7.equals("****")){
                    po_prstm.setString(7, "");
                }else{
                    po_prstm.setString(7, gs_parametro7); 
                }
            }
            if(gs_parametro8.length() > 0){
                if(gs_parametro8.equals("****")){
                    po_prstm.setString(8, "");
                }else{
                    po_prstm.setString(8, gs_parametro8); 
                }
            }
            if(gs_parametro9.length() > 0){
                if(gs_parametro9.equals("****")){
                    po_prstm.setString(9, "");
                }else{
                    po_prstm.setString(9, gs_parametro9); 
                }
            }
            if(gs_parametro10.length() > 0){
                if(gs_parametro10.equals("****")){
                    po_prstm.setString(10, "");
                }else{
                    po_prstm.setString(10, gs_parametro10); 
                }
            }
            
            if(gs_parametro11.length() > 0){
                if(gs_parametro11.equals("****")){
                    po_prstm.setString(11, "");
                }else{
                    po_prstm.setString(11, gs_parametro11); 
                }
            }
            if(gs_parametro12.length() > 0){
                if(gs_parametro12.equals("****")){
                    po_prstm.setString(12, "");
                }else{
                    po_prstm.setString(12, gs_parametro12); 
                }
            }
            if(gs_parametro13.length() > 0){
                if(gs_parametro13.equals("****")){
                    po_prstm.setString(13, "");
                }else{
                    po_prstm.setString(13, gs_parametro13); 
                }
            }
            if(gs_parametro14.length() > 0){
                if(gs_parametro14.equals("****")){
                    po_prstm.setString(14, "");
                }else{
                    po_prstm.setString(14, gs_parametro14); 
                }
            }
            if(gs_parametro15.length() > 0){
                if(gs_parametro15.equals("****")){
                    po_prstm.setString(15, "");
                }else{
                    po_prstm.setString(15, gs_parametro15); 
                }
            }
            if(gs_parametro16.length() > 0){
                if(gs_parametro16.equals("****")){
                    po_prstm.setString(16, "");
                }else{
                    po_prstm.setString(16, gs_parametro16); 
                }
            }
            if(gs_parametro17.length() > 0){
                if(gs_parametro17.equals("****")){
                    po_prstm.setString(17, "");
                }else{
                    po_prstm.setString(17, gs_parametro17); 
                }
            }
            if(gs_parametro18.length() > 0){
                if(gs_parametro18.equals("****")){
                    po_prstm.setString(18, "");
                }else{
                    po_prstm.setString(18, gs_parametro18); 
                }
            }
            if(gs_parametro19.length() > 0){
                if(gs_parametro19.equals("****")){
                    po_prstm.setString(19, "");
                }else{
                    po_prstm.setString(19, gs_parametro19); 
                }
            }
            if(gs_parametro20.length() > 0){
                if(gs_parametro20.equals("****")){
                    po_prstm.setString(20, "");
                }else{
                    po_prstm.setString(20, gs_parametro20); 
                }
            }
            if(gs_parametro21.length() > 0){
                if(gs_parametro21.equals("****")){
                    po_prstm.setString(21, "");
                }else{
                    po_prstm.setString(21, gs_parametro21); 
                }
            }
        }catch(Exception ex){
            System.out.println("Turnos.validaParametros="+ex.toString());
        }
        return po_prstm;
    }
    
    private void setNULLParamentros(){
        gs_parametro1 = ""; 
        gs_parametro2 = ""; 
        gs_parametro3 = ""; 
        gs_parametro4 = ""; 
        gs_parametro5 = ""; 
        gs_parametro6 = ""; 
        gs_parametro7 = ""; 
        gs_parametro8 = ""; 
        gs_parametro9 = "";
        gs_parametro10 = "";
        gs_parametro11 = ""; 
        gs_parametro12 = ""; 
        gs_parametro13 = ""; 
        gs_parametro14 = ""; 
        gs_parametro15 = ""; 
        gs_parametro16 = ""; 
        gs_parametro17 = ""; 
        gs_parametro18 = ""; 
        gs_parametro19 = "";
        gs_parametro20 = "";
        gs_parametro21 = "";
    }
    
    public static String ventanMensaje(String ps_parametros){
        String ls_ventana = "<script>";
        ls_ventana = ls_ventana + " var win = window.showModalDialog(\"gef_mensaje_ventana.jsp\", \"_blank\",\"resizable:no;status:no;dialogWidth:422px;dialogHeight:250px\");";
        ls_ventana = ls_ventana + " var ls_url = \"gcp_datosTurnos.jsp?"+ps_parametros+"\";";
        ls_ventana = ls_ventana + " var win = window.open(ls_url,target=\"DETALLE_TURNO\",\"frameborder:NO, border:0\");";                         
        ls_ventana = ls_ventana + " </script>";
        return ls_ventana;
    }
    
    public String getValor(String ps_sql){
        
        
        String ls_valor = "";
        gs_error = "OK";     
        String ls_paso = "1";
        java.sql.ResultSet  lo_result=null;
        gb_dataFound = false;
        java.sql.PreparedStatement l_prstm = null; 
        try{   
        
            
      
            l_prstm = validaParametros(g_conexion.getConexion().prepareStatement(ps_sql));
          

            
            ls_paso = "3";
            lo_result = l_prstm.executeQuery();
            ls_paso = "4";
            while (lo_result.next()) {
                gb_dataFound = true;
                if(ls_valor.equals("")){
                    ls_valor = lo_result.getString(1);            
                }else{
                    ls_valor = ls_valor + lo_result.getString(1);            
                }
                ls_paso = "5";
            }  
            ls_paso = "6";
            setNULLParamentros();
            ls_paso = "7";
        }catch(Exception ex){
            setNULLParamentros();
            gs_error = ex.toString() + " + [Turnos.getValor; Paso:"+ls_paso+"]";
            System.out.println(gs_error+"-->"+ps_sql);
        }finally{
            try{
                setNULLParamentros();
                if(lo_result != null){lo_result.close();}
                if(l_prstm != null){l_prstm.close();}
                
            }catch(Exception ex){}
            g_conexion.cerrarConexion();
        }
        return ls_valor;
    }
     
    
    public void registraPersona(String ps_tipoIdent,
                                String ps_ident,
                                String ps_tipoIdentRep,
                                String ps_identRep,                                
                                String ps_correo,
                                String ps_nombreCompleto,
                                String ps_nombreRepresenta,
                                String ps_nombres,
                                String ps_apellidos1,
                                String ps_apellidos2,                                
                                String ps_canal){
        
        gs_error = "OK";
        CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call SVK_api_turnos.p_registrapersona(?,?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            l_clStmt.setString(1, ps_tipoIdent);
            l_clStmt.setString(2, ps_ident);
            l_clStmt.setString(3, ps_tipoIdentRep);
            l_clStmt.setString(4, ps_identRep);
            l_clStmt.setString(5, ps_correo);
            l_clStmt.setString(6, ps_nombreCompleto);
            l_clStmt.setString(7, ps_nombreRepresenta);
            l_clStmt.setString(8, gs_error);
            l_clStmt.registerOutParameter(8, Types.VARCHAR);
            l_clStmt.setString(9, ps_nombres);
            l_clStmt.setString(10, ps_apellidos1);
            l_clStmt.setString(11, ps_apellidos2);
            l_clStmt.setString(12, ps_canal);
            
            l_clStmt.executeUpdate();            
            gs_error = l_clStmt.getString(8);
            
            g_conexion.commit();
            l_clStmt.close();
            
        }catch(Exception ex){
            gs_error = ex.toString() + " + [Turnos.registraPersona]";
            g_conexion.rollback();
        }finally{
            g_conexion.cerrarConexion();
        }
        
    }
    
    
    public String consultaPersona(String ps_tipoIdent,
                                   String ps_ident){
        
        gs_error = "OK";
        String ls_nombres = "";
        CallableStatement l_clStmt = null;
        
        try{
            gs_sql = "{call  ? := svk_api_datos_ex.svf_consulta_persona(?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(gs_sql);
            l_clStmt.setString(1, ls_nombres);
            l_clStmt.registerOutParameter(1, Types.VARCHAR);
            l_clStmt.setString(2, ps_tipoIdent);
            l_clStmt.setString(3, ps_ident);
            
            l_clStmt.executeUpdate();            
            ls_nombres = l_clStmt.getString(1);
            
            g_conexion.commit();
            
            l_clStmt.close();
        }catch(Exception ex){
            gs_error = ex.toString() + " + [Turnos.consultaPersona]";
            g_conexion.rollback();
        }finally{
            g_conexion.cerrarConexion();
        }
        return ls_nombres;
    }
    
    
    public void registraTurno(String ps_idHorarioOficina,
                              String ps_idOficina,
                              String ps_turno,
                              String ps_dia,
                              String ps_tipoIdent,
                              String ps_identificacion,
                              String ps_servicio,
                              String ps_alterno,
                              String ps_canal,
                              String ps_referencia_1){
        
        gs_error = "OK";
        this.setTurno(null);
        CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call SVK_api_turnos.svp_registraturno(?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            l_clStmt.setString(1, ps_idHorarioOficina);
            l_clStmt.setString(2, ps_idOficina);
            l_clStmt.setString(3, ps_turno); 
            l_clStmt.registerOutParameter(3, Types.VARCHAR);
            l_clStmt.setString(4, ps_dia);
            l_clStmt.setString(5, ps_tipoIdent);
            l_clStmt.setString(6, ps_identificacion);
            l_clStmt.setString(7, ps_servicio);
            l_clStmt.setString(8, ps_alterno);
            l_clStmt.setString(9, gs_error); 
            l_clStmt.registerOutParameter(9, Types.VARCHAR);
            l_clStmt.setString(10, ps_canal);  
            l_clStmt.setString(11, ps_referencia_1); 
            l_clStmt.executeUpdate();            
            
            this.setTurno(l_clStmt.getString(3));
            gs_error = l_clStmt.getString(9);
            
            
            g_conexion.commit();
            
            l_clStmt.close();
        }catch(Exception ex){
            gs_error = ex.toString() + " + [Turnos.registraTurno]";
            g_conexion.rollback();
        }finally{
            g_conexion.cerrarConexion();
        }
        
    }    
    
    public String getValorDefectoCombo(){
        return gs_valorDefectoCombo;    
    }
    
    public void setValorDefectoCombo(String ps_valorDefectoCombo){
        gs_valorDefectoCombo = ps_valorDefectoCombo;
    }
    
    public String getValoresCombo(String ps_sql, String ps_valorDefecto){
        
        String ls_valor = " ";
        gs_error = "OK";
        java.sql.ResultSet lo_result=null;
        

        
        java.sql.PreparedStatement l_prstm = null;
        
        try{       
           
    
            
            l_prstm = validaParametros(g_conexion.getConexion().prepareStatement(ps_sql));
            
            if(ps_sql.contains("ge_clases")){
                System.out.println();
            }
            
            lo_result = l_prstm.executeQuery();
            
           
            this.setValorDefectoCombo(null);
    
            while (lo_result.next()) {
      
                
                if(this.getValorDefectoCombo() == null){
                    this.setValorDefectoCombo(lo_result.getString(1));
                }
                
                if(ps_valorDefecto.equals(lo_result.getString(1))){
                    ls_valor = ls_valor + "<option value='"+lo_result.getString(1)+"' selected>"+lo_result.getString(2)+"</option>";
                }else{
                    ls_valor = ls_valor + "<option value='"+lo_result.getString(1)+"'>"+lo_result.getString(2)+"</option>";
                }
            }
            
            setNULLParamentros();
            if(lo_result != null){lo_result.close();}
            if(l_prstm != null){l_prstm.close();}
             
        }catch(Exception ex){
            setNULLParamentros();
            gs_error = ex.toString() + " + [Turnos.getValoresCombo]; SQL="+ps_sql;
            System.out.println(gs_error);
        }finally{
            try{
                if(lo_result != null){lo_result.close();}
                if(l_prstm != null){l_prstm.close();}
            }catch(Exception ex){
                
            }
            g_conexion.cerrarConexion();
        }
        return ls_valor;
    }
    
    public String configuraPagina(){
        String ls_script = "<script type=\"text/javascript\"> function imprSelec(muestra){ ";
        ls_script = ls_script + " var ficha=document.getElementById(muestra);";
        ls_script = ls_script + " var ventimp=window.open(' ','popimpr');";
        ls_script = ls_script + " ventimp.document.write(ficha.innerHTML);";
        ls_script = ls_script + " ventimp.document.close();";
        ls_script = ls_script + " ventimp.print();ventimp.close();} </script>";
        return ls_script;
    }
    
    public String generaTramite(String ps_idCliente,
                                String ps_idSolicitante,
                                String ps_idServicio,
                                String ps_idParametro1,
                                String ps_idValorParametro1,
                                String ps_idParametro2,
                                String ps_idValorParametro2,
                                String ps_idParametro3,
                                String ps_idValorParametro3,
                                String ps_idParametro4,
                                String ps_idValorParametro4,
                                String ps_idParametro5,
                                String ps_idValorParametro5,
                                String ps_canal,
                                String ps_tipoIdentificacion,
                                String ps_identificacion,
                                String ps_oficina,
                                String ps_area){
        
        gs_error = "OK";
        String ls_idTramite = "";
        java.sql.CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call GCK_TRX_Tramites_web.gcp_crea_tramite(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            l_clStmt.setString(1, ps_idCliente);
            l_clStmt.setString(2, ps_idSolicitante);
            l_clStmt.setString(3, ps_idServicio);
            l_clStmt.setString(4, ps_idParametro1);
            l_clStmt.setString(5, ps_idValorParametro1);
            l_clStmt.setString(6, ps_idParametro2);
            l_clStmt.setString(7, ps_idValorParametro2);
            l_clStmt.setString(8, ps_idParametro3);
            l_clStmt.setString(9, ps_idValorParametro3);
            l_clStmt.setString(10, ps_idParametro4);
            l_clStmt.setString(11, ps_idValorParametro4);
            l_clStmt.setString(12, ps_idParametro5);
            l_clStmt.setString(13, ps_idValorParametro5);
            l_clStmt.setString(14, ls_idTramite);l_clStmt.registerOutParameter(14, Types.VARCHAR);
            l_clStmt.setString(15, gs_error);l_clStmt.registerOutParameter(15, Types.VARCHAR);
            l_clStmt.setString(16, ps_canal);
            l_clStmt.setString(17, ps_tipoIdentificacion);
            l_clStmt.setString(18, ps_identificacion);
            l_clStmt.setString(19, ps_oficina);
            l_clStmt.setString(20, ps_area);
            l_clStmt.executeUpdate();            

            ls_idTramite = l_clStmt.getString(14);
            gs_error = l_clStmt.getString(15);
            
            if(gs_error == null){gs_error = "OK";}
            
            
            g_conexion.commit();
            
            l_clStmt.close();
            
        }catch(Exception ex){
            gs_error = ex.toString() + " + [Turnos.generaTramite]";
            g_conexion.rollback();
        }finally{
            g_conexion.cerrarConexion();
        }
        
        return ls_idTramite;
    }

    
    
public void siguienteTurno(String ps_idUsuario,
                           String ps_idEmpresa,
                           String ps_ip)   {
        
        CallableStatement   lo_preCallStmt=null;
        try{
            gs_sql = "{call EXK_API_TURNOS.EXP_Siguiente_Turno(?,?,?,?,?,?,?,?,?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_idUsuario);
            lo_preCallStmt.setString(2, ps_idEmpresa);
            lo_preCallStmt.setString(3, "");
            lo_preCallStmt.registerOutParameter(3, Types.VARCHAR);
            lo_preCallStmt.setString(4, "");
            lo_preCallStmt.registerOutParameter(4, Types.VARCHAR);
            lo_preCallStmt.setString(5, "");
            lo_preCallStmt.registerOutParameter(5, Types.VARCHAR);
            lo_preCallStmt.setString(6, "");
            lo_preCallStmt.registerOutParameter(6, Types.VARCHAR);
            lo_preCallStmt.setString(7, "");
            lo_preCallStmt.registerOutParameter(7, Types.VARCHAR);
            lo_preCallStmt.setString(8, "");
            lo_preCallStmt.registerOutParameter(8, Types.VARCHAR);
            lo_preCallStmt.setString(9, "");
            lo_preCallStmt.registerOutParameter(9, Types.VARCHAR);
            lo_preCallStmt.setString(10, "");
            lo_preCallStmt.registerOutParameter(10, Types.VARCHAR);
            lo_preCallStmt.setString(11, "");
            lo_preCallStmt.registerOutParameter(11, Types.VARCHAR);
            lo_preCallStmt.setString(12, ps_ip);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_idTramite          = lo_preCallStmt.getString(3);
            this.gs_secuencia            = lo_preCallStmt.getString(4);
            this.gs_tipoIdent          = lo_preCallStmt.getString(5);
            this.gs_identificacion     = lo_preCallStmt.getString(6);
            this.gs_nombreCompleto     = lo_preCallStmt.getString(7);
            this.gs_proceso            = lo_preCallStmt.getString(8);
            this.gs_error              = lo_preCallStmt.getString(9);
            this.gs_idTramiteActualiza = lo_preCallStmt.getString(10);
            this.gs_idTurno            = lo_preCallStmt.getString(11);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error =  gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
        
    }
    
    public void anulaTurno(String ps_idTurno,
                           String ps_observacion) {
        
        CallableStatement   lo_preCallStmt=null;
        try{
            gs_sql = "{call EXK_API_TURNOS.EXP_Anula_Turno(?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setLong(1, Long.parseLong(ps_idTurno));
            lo_preCallStmt.setString(2, ps_observacion);
            lo_preCallStmt.setString(3, "");
            lo_preCallStmt.registerOutParameter(3, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_error          = lo_preCallStmt.getString(3);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error =  gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
        
    }
    
    public void confirmaTurno(String ps_idTurno,
                              String ps_idOficina,
                              String ps_idUsuario) {
         
        CallableStatement   lo_preCallStmt=null;
        try{
            gs_sql = "{call EXK_API_TURNOS.exp_confirmaTurno(?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setLong(1, Long.parseLong(ps_idTurno));
            lo_preCallStmt.setString(2, ps_idOficina);
            lo_preCallStmt.setString(3, ps_idUsuario);
            lo_preCallStmt.setString(4, "");
            lo_preCallStmt.registerOutParameter(4, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_error          = lo_preCallStmt.getString(4);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error = gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }  
    
    public void agendaTurno(String ps_tramite,
                            String ps_tipoIdent,
                            String ps_identifiacion,
                            String ps_oficina,
                            String ps_fechaSolicita) {
         
        CallableStatement   lo_preCallStmt=null;
        try{
            gs_sql = "{call svk_api_turnos.svp_agendaturno(?,?,?,?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_tramite);
            lo_preCallStmt.setString(2, ps_tipoIdent);
            lo_preCallStmt.setString(3, ps_identifiacion);
            lo_preCallStmt.setString(4, ps_oficina);
            lo_preCallStmt.setString(5, ps_fechaSolicita);
            lo_preCallStmt.setString(6, "");
            lo_preCallStmt.registerOutParameter(6, Types.VARCHAR);
            lo_preCallStmt.setString(7, "");
            lo_preCallStmt.registerOutParameter(7, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_idTurno = lo_preCallStmt.getString(6);
            this.gs_error   = lo_preCallStmt.getString(7);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error =  gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }
    
    
    public void notificaTurno(String ps_idTurno,
                              String ps_idOficina,
                              String ps_idUsuario) {
        
        CallableStatement   lo_preCallStmt=null;
        try{
            gs_sql = "{call EXK_API_TURNOS.exp_notificaTurno(?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setLong(1, Long.parseLong(ps_idTurno));
            lo_preCallStmt.setString(2, ps_idOficina);
            lo_preCallStmt.setString(3, ps_idUsuario);
            lo_preCallStmt.setString(4, "");
            lo_preCallStmt.registerOutParameter(4, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_error          = lo_preCallStmt.getString(4);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error =  gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
        
    }   
    
    public void atiendeTurno(String ps_idTurno, String ps_idUsuario) {
        CallableStatement   lo_preCallStmt=null;
         
        try{
            gs_sql = "{call EXK_API_TURNOS.EXP_Atencion_Turno(?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setLong(1, Long.parseLong(ps_idTurno));
            lo_preCallStmt.setString(2, ps_idUsuario);
            lo_preCallStmt.setString(3, "");
            lo_preCallStmt.registerOutParameter(3, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_error          = lo_preCallStmt.getString(3);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error =  gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }
    
    
    
    public void finalizaTurno(String ps_idTurno, String ps_idUsuario) {
        CallableStatement   lo_preCallStmt=null;
        
        try{
            gs_sql = "{call EXK_API_TURNOS.EXP_Finaliza_Turno(?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setLong(1, Long.parseLong(ps_idTurno));
            lo_preCallStmt.setString(2, ps_idUsuario);
            lo_preCallStmt.setString(3, "");
            lo_preCallStmt.registerOutParameter(3, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();        
            
            this.gs_error          = lo_preCallStmt.getString(3);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error =  gs_error;
            }
            
        }catch(Exception ex){
            gs_error = ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }    
    
    
    public String getLogoEmpresa(){
        
         
        
        ResultSet lrs_rstSt = null;
  	PreparedStatement lps_pstmt = null;
        gs_error = "OK";
        
        String ls_logoEmpresa = "";
        
        String ls_sqlImagen = " select logo_menu from ge_logos_empresa t ";
        
        try{        
            lps_pstmt = g_conexion.getConexion().prepareStatement(ls_sqlImagen);
            //lps_pstmt.setString(1,Turnos.gs_empresa);
            
            lrs_rstSt = lps_pstmt.executeQuery();

            while (lrs_rstSt.next()){
                byte[] img = lrs_rstSt.getBytes(1);
                //ls_logoEmpresa = img.toString();
                //ls_logoEmpresa  = Base64.encode(img);
                
                ls_logoEmpresa  = javax.xml.bind.DatatypeConverter.printBase64Binary(img);
                //System.out.println(ls_logoEmpresa);
                break;
            }
        }catch(Exception ex){
            gs_error = ex.toString()+"(Turnos.getLogoEmpresa)";
        }
        try{
            g_conexion.cerrarConexion();
            if(lrs_rstSt != null){
                lrs_rstSt.close();
            }
            if(lps_pstmt != null){
                lps_pstmt.close();
            }
        }catch(Exception ex){
            gs_error = ex.toString()+"(Turnos.getLogoEmpresa)";
        }
        
        return ls_logoEmpresa;
    }
    
    
    public byte[] getAnexo_1(String ps_empresa){
        ResultSet lrs_rstSt = null;
  	PreparedStatement lps_pstmt = null;
        gs_error = "OK";
        
        String ls_sql = " select ANEXO_1 from SVT_EMPRESA s where s.ID_EMPRESA = ? ";
        byte[] ANEXO_1 = null;
        try{        
            lps_pstmt = g_conexion.getConexion().prepareStatement(ls_sql);
            lps_pstmt.setString(1,ps_empresa);
            
            lrs_rstSt = lps_pstmt.executeQuery();

            while (lrs_rstSt.next()){
                ANEXO_1 = lrs_rstSt.getBytes(1);
                break;
            }
        }catch(Exception ex){
            gs_error = ex.toString()+"(Turnos.getAnexo_1)";
        }
        try{
            g_conexion.cerrarConexion();
            if(lrs_rstSt != null){
                lrs_rstSt.close();
            }
            if(lps_pstmt != null){
                lps_pstmt.close();
            }
        }catch(Exception ex){
            gs_error = ex.toString()+"(Turnos.getAnexo_1)";
        }
        
        return ANEXO_1;
    }
    
     public byte[] getAnexo_2(String ps_empresa){
        ResultSet lrs_rstSt = null;
  	PreparedStatement lps_pstmt = null;
        gs_error = "OK";
        
        
        String ls_sql = "  select ANEXO_2 from SVT_EMPRESA s where s.ID_EMPRESA = ?  ";
        byte[] ANEXO_2 = null;
        try{        
            lps_pstmt = g_conexion.getConexion().prepareStatement(ls_sql);
            lps_pstmt.setString(1,ps_empresa);
            
            lrs_rstSt = lps_pstmt.executeQuery();

            while (lrs_rstSt.next()){
                ANEXO_2 = lrs_rstSt.getBytes(1);
                break;
            }
        }catch(Exception ex){
            gs_error = ex.toString()+"(Turnos.getAnexo_1)";
        }
        try{
            g_conexion.cerrarConexion();
            if(lrs_rstSt != null){
                lrs_rstSt.close();
            }
            if(lps_pstmt != null){
                lps_pstmt.close();
            }
        }catch(Exception ex){
            gs_error = ex.toString()+"(Turnos.getAnexo_1)";
        }
        
        return ANEXO_2;
    }
    
    public void exp_retornapersonaxplaca(String ps_placa) {
        CallableStatement   lo_preCallStmt=null;
        String ls_exito = "";
         
        try{
            gs_sql = "{call svk_api_datos_ex.exp_retornapersonaxplacaatm(?,?,?,?,?,?,?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_placa);
            lo_preCallStmt.setString(2, "");lo_preCallStmt.registerOutParameter(2, Types.VARCHAR);
            lo_preCallStmt.setString(3, "");lo_preCallStmt.registerOutParameter(3, Types.VARCHAR);
            lo_preCallStmt.setString(4, "");lo_preCallStmt.registerOutParameter(4, Types.VARCHAR);
            lo_preCallStmt.setString(5, "");lo_preCallStmt.registerOutParameter(5, Types.VARCHAR);
            lo_preCallStmt.setString(6, "");lo_preCallStmt.registerOutParameter(6, Types.VARCHAR);
            lo_preCallStmt.setString(7, "");lo_preCallStmt.registerOutParameter(7, Types.VARCHAR);
            lo_preCallStmt.setString(8, "");lo_preCallStmt.registerOutParameter(8, Types.VARCHAR);
            lo_preCallStmt.setString(9, "");lo_preCallStmt.registerOutParameter(9, Types.VARCHAR);
            lo_preCallStmt.setString(10, "");lo_preCallStmt.registerOutParameter(10, Types.VARCHAR);
            
            
            lo_preCallStmt.executeUpdate();  
            
            
            this.gs_tipoIdent      = lo_preCallStmt.getString(2);
            this.gs_identificacion = lo_preCallStmt.getString(3);
            this.gs_servicio       = lo_preCallStmt.getString(4);
            this.gs_nombres        = lo_preCallStmt.getString(5);
            this.gs_nombreCompleto = lo_preCallStmt.getString(6);
            this.gs_apellido1      = lo_preCallStmt.getString(7);
            this.gs_apellido2      = lo_preCallStmt.getString(8);
            
            ls_exito               = lo_preCallStmt.getString(9);            
            this.gs_error          = lo_preCallStmt.getString(10);
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                gs_error = gs_error + "";
                return;
            }
            
            if(this.gs_servicio == null){
                gs_error = "No se encontrÃ³ los dato de la placa" ;
            }
            
        }catch(Exception ex){
            gs_error = "exp_retornapersonaxplaca="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }
    
    public void exf_retoraColaArea(String ps_tramite,String ps_servicio,String ps_placa) {
        CallableStatement   lo_preCallStmt=null;
        String ls_exito = "";
        this.gs_idArea = "";
        this.gs_idArea = "";
        this.gs_motivo = "";
        this.gs_error = "OK";
        
  
         
        try{
            gs_sql = "{call svk_api_datos_ex.exf_retoraColaArea(?,?,?,?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_tramite);
            lo_preCallStmt.setString(2, ps_servicio);
            lo_preCallStmt.setString(3, ps_placa);
            lo_preCallStmt.setString(4, "");lo_preCallStmt.registerOutParameter(4, Types.VARCHAR);
            lo_preCallStmt.setString(5, "");lo_preCallStmt.registerOutParameter(5, Types.VARCHAR);
            lo_preCallStmt.setString(6, "");lo_preCallStmt.registerOutParameter(6, Types.VARCHAR);
            lo_preCallStmt.setString(7, "");lo_preCallStmt.registerOutParameter(7, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();  
            
            this.gs_motivo = lo_preCallStmt.getString(4);
            this.gs_idArea = lo_preCallStmt.getString(5);
            this.gs_idCola = lo_preCallStmt.getString(6);
            this.gs_error  = lo_preCallStmt.getString(7);
            
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
                return;
            }
     
        }catch(Exception ex){
            gs_error = "exf_retoraColaArea="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }   
    
    public String svp_valida_correo(String ps_tipo_Identificacion,
                                    String ps_identificacion, 
                                    String ps_nombres,
                                    String ps_correo,
                                    String ps_correo_verifica) {
        
        String ls_codigo_seguridad = ""; 
        CallableStatement   lo_preCallStmt=null;
        this.gs_motivo = "";
        this.gs_error = "OK";
        
  
         
        try{
            gs_sql = "{call svk_api_datos_ex.svp_valida_correo(?,?,?,?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_tipo_Identificacion);
            lo_preCallStmt.setString(2, ps_identificacion);
            lo_preCallStmt.setString(3, ps_nombres);
            lo_preCallStmt.setString(4, ps_correo);
            lo_preCallStmt.setString(5, ps_correo_verifica);
            lo_preCallStmt.setString(6, "");lo_preCallStmt.registerOutParameter(6, Types.VARCHAR);
            lo_preCallStmt.setString(7, "");lo_preCallStmt.registerOutParameter(7, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();  
            
            ls_codigo_seguridad = lo_preCallStmt.getString(6);
            this.gs_error     = lo_preCallStmt.getString(7);
            
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
            }
     
        }catch(Exception ex){
            gs_error = "svp_valida_correo="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
        return ls_codigo_seguridad;
    }    
    
    
    public String svp_correo_notificacion(String ps_tipo_Identificacion,
                                          String ps_identificacion, 
                                          String ps_nombres,
                                          String ps_correo) {
        
        String ls_codigo_seguridad = ""; 
        CallableStatement   lo_preCallStmt=null;
        this.gs_motivo = "";
        this.gs_error = "OK";
        
  
         
        try{
            gs_sql = "{call svk_api_datos_ex.svp_correo_notificacion(?,?,?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_tipo_Identificacion);
            lo_preCallStmt.setString(2, ps_identificacion);
            lo_preCallStmt.setString(3, ps_nombres);
            lo_preCallStmt.setString(4, ps_correo);
            lo_preCallStmt.setString(5, "");
            lo_preCallStmt.registerOutParameter(5, Types.VARCHAR);
            lo_preCallStmt.setString(6, "");
            lo_preCallStmt.registerOutParameter(6, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();  
            
            ls_codigo_seguridad = lo_preCallStmt.getString(5);
            this.gs_error     = lo_preCallStmt.getString(6);
            
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
            }
     
        }catch(Exception ex){
            gs_error = "svp_valida_correo="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
        return ls_codigo_seguridad;
    }    
    
  
    public void svp_ingresa_correo(String ps_tipo_Identificacion,
                                   String ps_identificacion, 
                                   String ps_correo) {
        
        CallableStatement   lo_preCallStmt=null;
        this.gs_error = "OK";
        
        try{
            gs_sql = "{call svk_api_datos_ex.svp_actualiza_correo(?,?,?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_tipo_Identificacion);
            lo_preCallStmt.setString(2, ps_identificacion);
            lo_preCallStmt.setString(3, ps_correo);
            lo_preCallStmt.setString(4, "");
            lo_preCallStmt.registerOutParameter(4, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();  
            
            this.gs_error     = lo_preCallStmt.getString(4);
            
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
            }
     
        }catch(Exception ex){
            gs_error = "svp_ingresa_correo="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }
    
    public void svp_acepta_turno(String ps_idTurno) {
        
        CallableStatement   lo_preCallStmt=null;
        this.gs_error = "OK";
        
        try{
            gs_sql = "{call svk_api_turnos.svp_acepta_turno(?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_idTurno);
            lo_preCallStmt.setString(2, "");
            lo_preCallStmt.registerOutParameter(2, Types.VARCHAR);
            
            lo_preCallStmt.executeUpdate();  
            
            this.gs_error     = lo_preCallStmt.getString(2);
            
            
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
            }
     
        }catch(Exception ex){
            gs_error = "svp_acepta_turno="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }        
    
    
    public void svp_notifica_emi_certificado(String ps_tramite) {
        
        CallableStatement   lo_preCallStmt=null;
        this.gs_error = "OK";
        
        try{
            gs_sql = "{call svk_api_datos_ex.svp_notifica_emi_certificado(?,?)}";
            lo_preCallStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            lo_preCallStmt.setString(1, ps_tramite);
            lo_preCallStmt.setString(2, "");
            lo_preCallStmt.registerOutParameter(2, Types.VARCHAR);
            lo_preCallStmt.executeUpdate();  
            this.gs_error     = lo_preCallStmt.getString(2);
            if(gs_error == null){gs_error = "OK";}
            
            if(gs_error.equals("OK")){
                g_conexion.commit();
            }else{
                g_conexion.rollback();
            }
     
        }catch(Exception ex){
            gs_error = "svp_notifica_emi_certificado="+ex.toString();
        }finally{
            cerrarCallStatement(lo_preCallStmt);
            g_conexion.cerrarConexion();
        }
    }  
    
    
    
    public void retornaVehivuloNuevo(String ps_valorConsulta) {

        gs_error = "OK";
        String ls_sql;
        java.sql.CallableStatement l_clStmt = null;
        try {
            ls_sql = "{call svk_api_datos_ex.exp_retornavehiculonuevo(?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
     
            l_clStmt.setString(1, ps_valorConsulta);
            l_clStmt.setString(2, "");
            l_clStmt.registerOutParameter(2, Types.VARCHAR);
            l_clStmt.setString(3, "");
            l_clStmt.registerOutParameter(3, Types.VARCHAR);
            l_clStmt.setString(4, "");
            l_clStmt.registerOutParameter(4, Types.VARCHAR);
            l_clStmt.setString(5, "");
            l_clStmt.registerOutParameter(5, Types.VARCHAR);                     
            
            l_clStmt.executeUpdate();
            g_conexion.getConexion().commit();
            
            
            this.gs_tipoIdent = l_clStmt.getString(2);
            this.gs_identificacion = l_clStmt.getString(3);
            this.gs_infraestrutctura  = l_clStmt.getString(4);
            gs_error = l_clStmt.getString(5);
            
            if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();

                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
    }
    
    
    public void aplica_credito(String ps_tramite,
                               String ps_servicio, 
                               String ps_tipo_identificacion, 
                               String ps_identificacion,
                               String ps_valor_parametro_1) {

        gs_error = "OK";
        String ls_sql;
        java.sql.CallableStatement l_clStmt = null;
        try {
            ls_sql = "{call svp_aplica_credito(?,?,?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
     
            l_clStmt.setString(1, ps_tramite);
            l_clStmt.setString(2, ps_servicio);
            l_clStmt.setString(3, ps_tipo_identificacion);
            l_clStmt.setString(4, ps_identificacion);
            l_clStmt.setString(5, ps_valor_parametro_1);
            l_clStmt.setString(6, "");
            l_clStmt.registerOutParameter(6, Types.VARCHAR);
            l_clStmt.setString(7, "");
            l_clStmt.registerOutParameter(7, Types.VARCHAR);                     
            
            l_clStmt.executeUpdate();
            g_conexion.getConexion().commit();
            
            this.gs_error = l_clStmt.getString(6);
            this.gs_codigo_error = l_clStmt.getString(7);
            
            
            if(gs_codigo_error == null){
                gs_error = "0";
            }
            if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                gs_codigo_error = "1";
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
    }    
        
    
    public void anula_tramite(String ps_tramite) {

        gs_error = "OK";
        String ls_sql;
        java.sql.CallableStatement l_clStmt = null;
        try {
            ls_sql = "{call svk_api_datos_ex.svp_anula_tramite(?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
     
            l_clStmt.setString(1, ps_tramite);
            l_clStmt.setString(2, "");
            l_clStmt.registerOutParameter(2, Types.VARCHAR);              
            
            l_clStmt.executeUpdate();
            g_conexion.getConexion().commit();
            
            this.gs_error = l_clStmt.getString(2);
                        
            if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
    }   
    
    public void factura_multa(String ps_placa, String ps_mes) {

        gs_error = "OK";
        String ls_sql;
        java.sql.CallableStatement l_clStmt = null;
        try {
            ls_sql = "{call FAP_MULTAS_CALENDARIO(?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
     
            l_clStmt.setString(1, ps_placa);
            l_clStmt.setString(2, "");
            l_clStmt.registerOutParameter(2, Types.VARCHAR);     
            l_clStmt.setString(3, "");
            l_clStmt.registerOutParameter(3, Types.VARCHAR);   
            l_clStmt.setString(4, ps_mes);
            
            l_clStmt.executeUpdate();
            g_conexion.getConexion().commit();
            
            this.gs_factura_multa = l_clStmt.getString(2);
            this.gs_error = l_clStmt.getString(3);
            
                        
            if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
    } 
    
    private void cerrarCallStatement(CallableStatement po_preCallStmt){
        try{
            if(po_preCallStmt != null ){
                po_preCallStmt.close();
            }
        }catch(Exception ex){
            
        }
    }

    public String getIdArea() {
        return gs_idArea;
    }

    public String getIdCola() {
        return gs_idCola;
    }

    public String getMotivo() {
        return gs_motivo;
    }

    public void setIdArea(String gs_idArea) {
        this.gs_idArea = gs_idArea;
    }

    public void setIdCola(String gs_idCola) {
        this.gs_idCola = gs_idCola;
    }

    public void setMotivo(String gs_motivo) {
        this.gs_motivo = gs_motivo;
    }


    
    

    public void setTurno(String ps_turno){
        this.gs_tuno = ps_turno;
    }
    
    public String getTurno(){
        return this.gs_tuno;
    }

    public void setPs_parametro1(String ps_parametro1) {
        this.gs_parametro1 = new String(ps_parametro1);
        //System.out.println("gs_parametro1="+gs_parametro1);
        if(gs_parametro1 == null){
            gs_parametro1 = "";
        }
        if(gs_parametro1.length() == 0){gs_parametro1 = "****";}
        
    }

    public void setPs_parametro10(String ps_parametro10) {
        this.gs_parametro10 = new String(ps_parametro10);
        if(gs_parametro10 == null){gs_parametro10 = "";}
        if(gs_parametro10.length() == 0){gs_parametro10 = "****";}
        
    }

    public void setPs_parametro2(String ps_parametro2) {
        this.gs_parametro2 = new String(ps_parametro2);
        if(gs_parametro2 == null){gs_parametro2 = "";}
        if(gs_parametro2.length() == 0){gs_parametro2 = "****";}
        
    }

    public void setPs_parametro3(String ps_parametro3) {
        this.gs_parametro3 = new String(ps_parametro3);
        if(gs_parametro3 == null){gs_parametro3 = "";}
        if(gs_parametro3.length() == 0){gs_parametro3 = "****";}
        
    }

    public void setPs_parametro4(String ps_parametro4) {
        this.gs_parametro4 = new String(ps_parametro4);
        if(gs_parametro4 == null){gs_parametro4 = "";}
        if(gs_parametro4.length() == 0){gs_parametro4 = "****";}
        
    }

    public void setPs_parametro5(String ps_parametro5) {
        this.gs_parametro5 = new String(ps_parametro5);
        if(gs_parametro5 == null){gs_parametro5 = "";}
        if(gs_parametro5.length() == 0){gs_parametro5 = "****";}
        
    }

    public void setPs_parametro6(String ps_parametro6) {
        this.gs_parametro6 = new String(ps_parametro6);
        if(gs_parametro6 == null){gs_parametro6 = "";}
        if(gs_parametro6.length() == 0){gs_parametro6 = "****";}
        
    }

    public void setPs_parametro7(String ps_parametro7) {
        this.gs_parametro7 = new String(ps_parametro7);
        if(gs_parametro7 == null){gs_parametro7 = "";}
        if(gs_parametro7.length() == 0){gs_parametro7 = "****";}
        
    }

    public void setPs_parametro8(String ps_parametro8) {
        this.gs_parametro8 = new String(ps_parametro8);
        if(gs_parametro8 == null){gs_parametro8 = "";}
        if(gs_parametro8.length() == 0){gs_parametro8 = "****";}
        
    }

    public void setPs_parametro9(String ps_parametro9) {
        this.gs_parametro9 = new String(ps_parametro9);
        if(gs_parametro9 == null){gs_parametro9 = "";}
        if(gs_parametro9.length() == 0){gs_parametro9 = "****";}
        
    }

    public void setPs_parametro11(String ps_parametro11) {
        this.gs_parametro11 = new String(ps_parametro11);
        if(gs_parametro11 == null){gs_parametro11 = "";}
        if(gs_parametro11.length() == 0){gs_parametro11 = "****";}
        
    }

    public void setPs_parametro12(String ps_parametro12) {
        this.gs_parametro12 = new String(ps_parametro12);
        if(gs_parametro12 == null){gs_parametro12 = "";}
        if(gs_parametro12.length() == 0){gs_parametro12 = "****";}
        
    }

    public void setPs_parametro13(String ps_parametro13) {
        this.gs_parametro13 = new String(ps_parametro13);
        if(gs_parametro13 == null){gs_parametro13 = "";}
        if(gs_parametro13.length() == 0){gs_parametro13 = "****";}
        
    }

    public void setPs_parametro14(String ps_parametro14) {
        this.gs_parametro14 = new String(ps_parametro14);
        if(gs_parametro14 == null){gs_parametro14 = "";}
        if(gs_parametro14.length() == 0){gs_parametro14 = "****";}
        
    }

    public void setPs_parametro15(String ps_parametro15) {
        this.gs_parametro15 = new String(ps_parametro15);
        if(gs_parametro15 == null){gs_parametro15 = "";}
        if(gs_parametro15.length() == 0){gs_parametro15 = "****";}
        
    }

    public void setPs_parametro16(String ps_parametro16) {
        this.gs_parametro16 = new String(ps_parametro16);
        if(gs_parametro16 == null){gs_parametro16 = "";}
        if(gs_parametro16.length() == 0){gs_parametro16 = "****";}
        
    }

    public void setPs_parametro17(String ps_parametro17) {
        this.gs_parametro17 = new String(ps_parametro17);
        if(gs_parametro17 == null){gs_parametro17 = "";}
        if(gs_parametro17.length() == 0){gs_parametro17 = "****";}
        
    }

    public void setPs_parametro18(String ps_parametro18) {
        this.gs_parametro18 = new String(ps_parametro18);
        if(gs_parametro18 == null){gs_parametro18 = "";}
        if(gs_parametro18.length() == 0){gs_parametro18 = "****";}
        
    }

    public void setPs_parametro19(String ps_parametro19) {
        this.gs_parametro19 = new String(ps_parametro19);
        if(gs_parametro19 == null){gs_parametro19 = "";}
        if(gs_parametro19.length() == 0){gs_parametro19 = "****";}
    }

    public void setPs_parametro20(String ps_parametro20) {
        this.gs_parametro20 = new String(ps_parametro20);
        if(gs_parametro20 == null){gs_parametro20 = "";}
        if(gs_parametro20.length() == 0){gs_parametro20 = "****";}
        
    }

    public void setPs_parametro21(String ps_parametro21) {
        this.gs_parametro21 = new String(ps_parametro21);
        if(gs_parametro21 == null){gs_parametro21 = "";}
        if(gs_parametro21.length() == 0){gs_parametro21 = "****";}
        
    }

    public String getGs_idTramite() {
        return gs_idTramite;
    }

    public String getGs_idTramiteActualiza() {
        return gs_idTramiteActualiza;
    }

    public String getGs_idTurno() {
        return gs_idTurno;
    }

    public String getGs_identificacion() {
        return gs_identificacion;
    }

    public String getGs_nombreCompleto() {
        return gs_nombreCompleto;
    }

    public String getGs_proceso() {
        return gs_proceso;
    }

    public String getGs_secuencia() {
        return gs_secuencia;
    }

    public String getGs_tipoIdent() {
        return gs_tipoIdent;
    }

    public void setAmbiente(String gs_ambiente) {
        this.gs_ambiente = gs_ambiente;
    }



    public void setOficina(String gs_oficina) {
        this.gs_oficina = gs_oficina;
    }

    public void setUsuarioConectado(String gs_usuarioConectado) {
        this.gs_usuarioConectado = gs_usuarioConectado;
    }

    public String getAmbiente() {
        return gs_ambiente;
    }


    public String getOficina() {
        return gs_oficina;
    }

    public String getUsuarioConectado() {
        return gs_usuarioConectado;
    }

    public void setIpModulo(String gs_ipModulo) {
        this.gs_ipModulo = gs_ipModulo;
    }
    
    
    public String getIpModulo() {
        return gs_ipModulo;
    }

    public String getEmpresa() {
        return gs_empresa;
    }
    
    public void setEmpresa(String ps_empresa) {
        this.gs_empresa = ps_empresa;
    }  

    
    
    ////////////////////////
    
    public String  registrapagot(String numident,
                                String valor,
                                String codauth,
                                String fecha,                                
                                String tramite, String GSDATASOURCE, String ids){
        
        String gs_retorno;
        String ls_sql="";
        gs_retorno = "0;";
         java.sql.CallableStatement l_clStmt = null;
        try{
            ls_sql = "{call isk_api_wsbancos.isp_pago(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
           
            
            l_clStmt.setString(1, "CED");
            l_clStmt.setString(2, numident);
            l_clStmt.setString(3, "CIT");
            l_clStmt.setString(4, valor);
            l_clStmt.setString(5, ids);
            l_clStmt.setString(6, "DTA");
            l_clStmt.setString(7, "403");
            l_clStmt.setString(8, "VEN");
            l_clStmt.setString(9, "GUA");
            l_clStmt.setString(10, fecha);
            l_clStmt.setString(11, fecha);
            l_clStmt.setString(12, "");

            l_clStmt.registerOutParameter(13, Types.VARCHAR);
            l_clStmt.registerOutParameter(14, Types.VARCHAR);
            l_clStmt.registerOutParameter(15, Types.VARCHAR);
            l_clStmt.registerOutParameter(16, Types.VARCHAR);
            
             l_clStmt.setString(17, "****");
             l_clStmt.setString(18, "TCR");
             l_clStmt.setString(19, codauth);
             
            l_clStmt.execute();
            
            String pv_coderror = (String) l_clStmt.getObject(13);
            String pv_mensaje = (String) l_clStmt.getObject(14);
            String pv_codigotrx = (String) l_clStmt.getObject(15);
            gs_retorno = (String) l_clStmt.getObject(16);
            
            if (gs_retorno == null )
            {
              gs_retorno="";
            }
            else
            {
              gs_retorno = pv_coderror;
            }    
            
              if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
        
        return gs_retorno;
        
    }
    
    
    public String  registralog(String pv_id_autorizacion,
                                String pv_id_persona,
                                String pv_tarjeta,
                                String pv_nombre_completo,                                
                                String pv_correo_eletronico, 
                                String pv_id_pago, 
                                String monto,
                                String GSDATASOURCE){
        
        String gs_retorno;
        String ls_sql="";
        gs_retorno = "0;";
         java.sql.CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call isk_api_wsbancos.isk_log_pago(?,?,?,?,?,?,?)}";
             l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
           
            /*
              pv_id_autorizacion in varchar, 
                      pv_id_persona in varchar,
                      pv_tarjeta in varchar,
                      pv_nombre_completo in varchar,
                      pv_correo_eletronico in varchar,
                      pv_id_pago in varchar,
                      monto in varchar
            */
            l_clStmt.setInt(1, Integer.parseInt(pv_id_autorizacion));
            l_clStmt.setInt(2, Integer.parseInt(pv_id_persona));
            l_clStmt.setString(3, pv_tarjeta);
            l_clStmt.setString(4, pv_nombre_completo);
            l_clStmt.setString(5, pv_correo_eletronico);
            l_clStmt.setString(6, pv_id_pago);
            l_clStmt.setString(7, monto);
             
            l_clStmt.execute();
            
          if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
        return gs_retorno;
        
    }    
    
    
    
      public String  registrapagoc(String numident,
                                String valor,
                                String codauth,
                                String fecha,                                
                                String tramite, String GSDATASOURCE, String ids){
        
        String gs_retorno;
        String ls_sql="";
        gs_retorno = "0;";
         java.sql.CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call isk_api_wsbancos.isp_pago(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
              l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);
           
           /*
                      pv_bancotarj_numero   IN VARCHAR2 DEFAULT NULL,
                     pv_formapago          IN VARCHAR2 DEFAULT NULL,  TAR
                     pv_codigoautorizacion IN VARCHAR2 DEFAULT NULL
            */
            l_clStmt.setString(1, "CED");
            l_clStmt.setString(2, numident);
            l_clStmt.setString(3, "SOL");
            l_clStmt.setString(4, valor);
            l_clStmt.setString(5, ids);
            l_clStmt.setString(6, "DTA");
            l_clStmt.setString(7, "403");
            l_clStmt.setString(8, "VEN");
            l_clStmt.setString(9, "GUA");
            l_clStmt.setString(10, fecha);
            l_clStmt.setString(11, fecha);
            l_clStmt.setString(12, tramite);

            l_clStmt.registerOutParameter(13, Types.VARCHAR);
            l_clStmt.registerOutParameter(14, Types.VARCHAR);
            l_clStmt.registerOutParameter(15, Types.VARCHAR);
            l_clStmt.registerOutParameter(16, Types.VARCHAR);
            
             l_clStmt.setString(17, "****");
             l_clStmt.setString(18, "TCR");
             l_clStmt.setString(19, codauth);
            l_clStmt.execute();
            
            String pv_coderror = (String) l_clStmt.getObject(13);
            String pv_mensaje = (String) l_clStmt.getObject(14);
            String pv_codigotrx = (String) l_clStmt.getObject(15);
            gs_retorno = (String) l_clStmt.getObject(16);
            
            if (gs_retorno == null )
            {
              gs_retorno="";
            }
            else
            {
              gs_retorno = pv_coderror;
            }    
            
            if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }
   
        return gs_retorno;
        
    }
     

    public String  registrapago_consul(String idpersona, String GSDATASOURCE){
      
         String gs_retorno;
        String ls_sql="";
        gs_retorno = "0;";
        java.sql.CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call isk_api_wsbancos.isk_lista_conv(?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(ls_sql);        
            
            l_clStmt.setString(1, idpersona);
            l_clStmt.registerOutParameter(2, Types.VARCHAR);

            l_clStmt.execute();
            
            gs_retorno = (String) l_clStmt.getObject(2);

                       
            if(gs_error == null){
                gs_error = "OK";
            }

        } catch (Exception ex) {
            try {
                gs_error = ex.toString();
                g_conexion.getConexion().rollback();
            } catch (SQLException ex1) {
                
            }

        } finally {
           g_conexion.getConn().closeQuiet(l_clStmt);
        }

        
        return gs_retorno;
        
    }
    
    
       public List<String> getValorTok(String ps_sql,String GSDATASOURCE){
       String gs_retorno;
        String ls_sql="";
        gs_retorno = "0;";
        java.sql.CallableStatement l_clStmt = null;
        List<String> ls_valor = new ArrayList<String>(); 
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = g_conexion.getConexion().prepareStatement("select identificacion, nombre_completo, correo_eletronico from SVT.SVT_EX_ACCESOS where id_acceso="+ps_sql);
            lo_result = l_prstm.executeQuery();
            while (lo_result.next()) {
                  ls_valor.add(lo_result.getString(1));    
                  ls_valor.add(lo_result.getString(2));  
                  ls_valor.add(lo_result.getString(3));  
            }  
        }catch(Exception ex){
                    ls_valor.add(ex.getMessage());    
                  ls_valor.add(ex.getMessage());  
                  ls_valor.add(ex.getMessage());  
        }finally{
            //g_conexion.cerrarConexion();
      
        
            try{
                g_conexion.cerrarConexion();
                if(lo_result != null){
                    lo_result.close();
                }
                if(l_prstm != null){
                    l_prstm.close();
                }
            }catch(Exception ex){
                gs_error = ex.toString() ;
            }
          }
        return ls_valor;
    }
     
    
       public String setdeleteTok(String ps_sql,String GSDATASOURCE){
         String gs_retorno;
        String ls_sql="";
        gs_retorno = "0;";
        java.sql.CallableStatement l_clStmt = null;
        String ls_valor = "0";   
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = g_conexion.getConexion().prepareStatement("delete from SVT.SVT_EX_ACCESOS where id_acceso="+ps_sql);
            l_prstm.execute();
            return "1";
        }catch(Exception ex){
            return "0";
        }finally{
            //g_conexion.cerrarConexion();
            
                        try{
                       g_conexion.cerrarConexion();
                       if(lo_result != null){
                           lo_result.close();
                       }
                       if(l_prstm != null){
                           l_prstm.close();
                       }
                   }catch(Exception ex){
                       gs_error = ex.toString() ;
                   }
        }
        
        

    }
    
       
    ////////////
    
}
