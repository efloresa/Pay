package Payments;


import turneroweb.*;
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
import com.yoveri.conexion.Conexion;
/**
 *
 * @author cquinzo
 */
public class PagosAxis {
    
        public String gs_retorno;
        private String gs_sql;
        private Conexion db_con = null;
        private CallableStatement l_clStmt = null;
        
       public PagosAxis(){       
        }
        
        public String  registrapagot(String numident,
                                String valor,
                                String codauth,
                                String fecha,                                
                                String tramite, String GSDATASOURCE, String ids){
        
        gs_retorno = "0;";
        db_con = new Conexion(GSDATASOURCE);
        try{
            gs_sql = "{call isk_api_wsbancos.isp_pago(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = db_con.getConnection().prepareCall(gs_sql);
           
            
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
            
            //gs_retorno = gs_retorno+";"+pv_coderror;
            db_con.commit();
            
           
        }catch(Exception ex){
            gs_retorno =  "1; " + ex.toString() ;
            db_con.rollback();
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
        
        gs_retorno = "0;";
        db_con = new Conexion(GSDATASOURCE);
        try{
            gs_sql = "{call isk_api_wsbancos.isk_log_pago(?,?,?,?,?,?,?)}";
            l_clStmt = db_con.getConnection().prepareCall(gs_sql);
           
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
            
            //gs_retorno = gs_retorno+";"+pv_coderror;
            db_con.commit();
            
           
        }catch(Exception ex){
            gs_retorno =  "1; " + ex.toString() ;
            db_con.rollback();
        }

        
        return gs_retorno;
        
    }    

        
     public String  registrapagoc(String numident,
                                String valor,
                                String codauth,
                                String fecha,                                
                                String tramite, String GSDATASOURCE, String ids){
        
        gs_retorno = "0;";
        db_con = new Conexion(GSDATASOURCE);
        try{
            gs_sql = "{call isk_api_wsbancos.isp_pago(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = db_con.getConnection().prepareCall(gs_sql);
           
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
            
            //gs_retorno = gs_retorno+";";
            db_con.commit();
            
           
        }catch(Exception ex){
            gs_retorno =  "1; " + ex.toString() ;
            db_con.rollback();
        }

        
        return gs_retorno;
        
    }
     
     
       public String  registrapago_consul(String idpersona, String GSDATASOURCE){
        
        gs_retorno = "0;";
        db_con = new Conexion(GSDATASOURCE);
        try{
            gs_sql = "{call isk_api_wsbancos.isk_lista_conv(?,?)}";
            l_clStmt = db_con.getConnection().prepareCall(gs_sql);         
            
            l_clStmt.setString(1, idpersona);
            l_clStmt.registerOutParameter(2, Types.VARCHAR);

            l_clStmt.execute();
            
            gs_retorno = (String) l_clStmt.getObject(2);

            
           
        }catch(Exception ex){
            gs_retorno =  "1; " + ex.toString() ;

        }

        
        return gs_retorno;
        
    }
     
       
      public List<String> getValorTok(String ps_sql,String GSDATASOURCE){
        db_con = new Conexion(GSDATASOURCE);
        List<String> ls_valor = new ArrayList<String>(); 
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = db_con.getConnection().prepareStatement("select identificacion, nombre_completo, correo_eletronico from SVT.SVT_EX_ACCESOS where id_acceso="+ps_sql);
            lo_result = l_prstm.executeQuery();
            while (lo_result.next()) {
                  ls_valor.add(lo_result.getString(1));    
                  ls_valor.add(lo_result.getString(2));  
                  ls_valor.add(lo_result.getString(3));  
            }  
        }catch(Exception ex){

        }finally{
            //g_conexion.cerrarConexion();
        }
        return ls_valor;
    }
     
    
    public String setdeleteTok(String ps_sql,String GSDATASOURCE){
        db_con = new Conexion(GSDATASOURCE);
        String ls_valor = "0";   
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = db_con.getConnection().prepareStatement("delete from SVT.SVT_EX_ACCESOS where id_acceso="+ps_sql);
            l_prstm.execute();
            return "1";
        }catch(Exception ex){
            return "0";
        }finally{
            //g_conexion.cerrarConexion();
        }

    }
     
    
        
    public void cerrar()
    {
       db_con.closeQuiet(l_clStmt);
    }
     
     
        
        
}
