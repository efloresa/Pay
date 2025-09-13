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

/**
 *
 * @author cquinzo
 */
public class RegistroAxis {
    
        private Conexion g_conexion;
        public String gs_retorno;
        private String gs_sql;
        
       public RegistroAxis(Conexion p_conexion){       
            if(p_conexion == null){
                System.out.println("Conexion es nula");
            }

            this.g_conexion = p_conexion;
        }
        
        public String  registrapago(String numident,
                                String valor,
                                String codauth,
                                String fecha,                                
                                String tramite){
        
        gs_retorno = "0;";
        CallableStatement l_clStmt = null;
        try{
            gs_sql = "{call isk_api_wsbancos.isp_pago(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
            l_clStmt = g_conexion.getConexion().prepareCall(gs_sql);
            
            l_clStmt.setString(1, "CED");
            l_clStmt.setString(2, numident);
            l_clStmt.setString(3, "REN");
            l_clStmt.setString(4, valor);
            l_clStmt.setString(5, codauth);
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
            l_clStmt.execute();
            
            String pv_coderror = (String) l_clStmt.getObject(13);
            String pv_mensaje = (String) l_clStmt.getObject(14);
            String pv_codigotrx = (String) l_clStmt.getObject(15);
            gs_retorno = (String) l_clStmt.getObject(16);
            
            gs_retorno = gs_retorno+";";
            g_conexion.commit();
            
           
        }catch(Exception ex){
            gs_retorno =  "1; " + ex.toString() ;
            g_conexion.rollback();
        }
        
        return gs_retorno;
        
    }

        
    public void cerrar()
    {
       g_conexion.cerrarConexion();
    }
     
        
         
    public List<String> getValorTok(String ps_sql){
        
        List<String> ls_valor = new ArrayList<String>(); 
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = g_conexion.getConexion().prepareStatement(ps_sql);
            lo_result = l_prstm.executeQuery();
            while (lo_result.next()) {
                  ls_valor.add(1,lo_result.getString(1));    
                  ls_valor.add(2,lo_result.getString(2));  
                  ls_valor.add(3,lo_result.getString(3));  
            }  
        }catch(Exception ex){

        }finally{
            //g_conexion.cerrarConexion();
        }
        return ls_valor;
    }
     
    
    public String setdeleteTok(String ps_sql){
        
        String ls_valor = "0";   
        java.sql.ResultSet  lo_result=null;
        java.sql.PreparedStatement l_prstm = null; 
        try{          
            l_prstm = g_conexion.getConexion().prepareStatement(ps_sql);
            l_prstm.execute();
            return "1";
        }catch(Exception ex){
            return "0";
        }finally{
            g_conexion.cerrarConexion();
        }

    }
     
        
        
}
