/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package turneroweb;

import com.yoveri.conexion.DatosConexion;
import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;
import javax.servlet.ServletContext;

/**
 *
 * @author JOEL
 */
public class Conexion {
    
    private com.yoveri.conexion.Conexion go_conn;
    
    public String gs_usuario = "SVT";
    public String gs_servidor = "srvpruebas";
    public String gs_version = "AXIS - VersiÃƒÂ³n 4.0";
    public String gs_empresa;
    
    public String gs_utilizaPool;
    
    
    private DatosConexion go_datosConexion;
    private ServletContext go_pageContex;
    private Properties go_propiedades;
    private String gs_ambiente;
    private String gs_error;
    
    public Conexion(com.yoveri.conexion.Conexion p_conn,ServletContext po_pageContex,String ps_ambiente){
        this.go_conn = p_conn;
        go_pageContex = po_pageContex;
        gs_ambiente = ps_ambiente;
        gs_error = "OK";
        gs_utilizaPool = "false";
        
        if(gs_ambiente == null){gs_ambiente = "PRUEBA";}
        try{ 
            go_propiedades = new Properties();
            FileInputStream in = new FileInputStream(go_pageContex.getRealPath("configuracion"+File.separator+"conexion.properties"));
            go_propiedades.load(in);
            in.close(); 
            
            this.gs_servidor = go_propiedades.getProperty(gs_ambiente+".sid");
            this.gs_usuario = go_propiedades.getProperty(gs_ambiente+".usuario");
            this.gs_version = go_propiedades.getProperty(gs_ambiente+".version");
            this.gs_empresa = go_propiedades.getProperty(gs_ambiente+".EMPRESA");
            this.gs_utilizaPool = go_propiedades.getProperty(gs_ambiente+".utilizaPool");
            
            
            
      
        }catch(Exception ex){
            System.out.println("Conexion.Conexion="+ex.toString());
            gs_error = "Conexion.Conexion="+ex.toString();
        }
        
    }
    
    public Conexion(ServletContext po_pageContex,String ps_ambiente){
        
        go_pageContex = po_pageContex;
        gs_ambiente = ps_ambiente;
        conectar();
    }
    
    public void conectar(){
        gs_error = "OK";
        gs_utilizaPool = "false";
        
        if(gs_ambiente == null){gs_ambiente = "PRUEBA";}
        try{ 
            go_propiedades = new Properties();
            FileInputStream in = new FileInputStream(go_pageContex.getRealPath("configuracion"+File.separator+"conexion.properties"));
            go_propiedades.load(in);
            in.close(); 
            
            this.gs_servidor = go_propiedades.getProperty(gs_ambiente+".sid");
            this.gs_usuario = go_propiedades.getProperty(gs_ambiente+".usuario");
            this.gs_version = go_propiedades.getProperty(gs_ambiente+".version");
            this.gs_empresa = go_propiedades.getProperty(gs_ambiente+".EMPRESA");
            this.gs_utilizaPool = go_propiedades.getProperty(gs_ambiente+".utilizaPool");
            
            
            
            if(gs_utilizaPool.equals("true")){
                go_conn = new com.yoveri.conexion.Conexion(go_propiedades.getProperty(gs_ambiente+".DATASOURCE"));
            }else{
                go_datosConexion = new DatosConexion();
                go_datosConexion.setBase_dato(go_propiedades.getProperty(gs_ambiente+".bd"));
                go_datosConexion.setBalanceo(go_propiedades.getProperty(gs_ambiente+".balanceo"));
                go_datosConexion.setDir_ip(go_propiedades.getProperty(gs_ambiente+".ip"));
                go_datosConexion.setDir_ip2(go_propiedades.getProperty(gs_ambiente+".ip2"));
                go_datosConexion.setPuerto(go_propiedades.getProperty(gs_ambiente+".puerto"));
                go_datosConexion.setDriver(go_propiedades.getProperty(gs_ambiente+".driver"));
                go_datosConexion.setSid(go_propiedades.getProperty(gs_ambiente+".sid"));
                go_datosConexion.setUsuario(go_propiedades.getProperty(gs_ambiente+".usuario"));
                go_datosConexion.setClave(go_propiedades.getProperty(gs_ambiente+".clave"));
                go_conn = new com.yoveri.conexion.Conexion(go_datosConexion);
            }
        }catch(Exception ex){
            System.out.println("Conexion.Conexion="+ex.toString());
            gs_error = "Conexion.Conexion="+ex.toString();
        }
    }
    
    public java.sql.Connection getConexion(){
        try{
            if(go_conn.getConnection() == null){
                 conectar();
            }
        }catch(Exception ex){
            System.out.println("Conexion.Conexion="+ex.toString());
            gs_error = "Conexion.Conexion="+ex.toString();
        }
        return go_conn.getConnection();
    }
    
    public com.yoveri.conexion.Conexion getConn(){
         return go_conn;
    }
    
    public String getError(){
        return gs_error; 
    }
    
    public void cerrarConexion(){
        if(gs_utilizaPool.equals("true")){
            if(go_conn != null){
                //go_conn.close();
            }
        }
    }
    
    public void  rollback(){
        if(go_conn != null){
            go_conn.rollback();
        }
    }
    
    public void  commit(){
        if(go_conn != null){
            go_conn.commit();
        }
    }
    
    public void close(){
        if(go_conn != null){
            go_conn.close();
        }
    }
}
