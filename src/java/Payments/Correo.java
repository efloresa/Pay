/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Payments;

import java.sql.CallableStatement;
import java.util.*;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;
import javax.servlet.ServletContext;

public class Correo {
    
   
       
    	private final Properties properties = new Properties();
	private String password;
	private Session session;

	public Correo() {
/*
		properties.put("mail.smtp.host", "smtp.gmail.com");
	        properties.put("mail.smtp.starttls.enable", "true");
		properties.put("mail.smtp.port",587);
		properties.put("mail.smtp.mail.sender","mba.paul.alvarez@gmail.com");
		properties.put("mail.smtp.user", "mba.paul.alvarez@gmail.com");
		properties.put("mail.smtp.auth", "true");
 */                        
         
           
                properties.put("mail.smtp.host", "10.9.10.66");
	        //properties.put("mail.smtp.starttls.enable", "true");
		properties.put("mail.smtp.port",25);               
		properties.put("mail.smtp.mail.sender","notificaciones@atm.gob.ec");
		properties.put("mail.smtp.user", "notificaciones@atm.gob.ec");
		properties.put("mail.smtp.auth", "true");
              
            
		session = Session.getDefaultInstance(properties);
	}
      
     
	public String sendEmail(String []val){

		try{
                   
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress((String)properties.get("mail.smtp.mail.sender")));
			message.addRecipient(Message.RecipientType.TO, new InternetAddress(val[10]));
			message.setSubject("Pago de Tarjeta de Credito - ATM ");
			message.setText("Pago de Tarjeta de Credito - ATM  ");                       
                        
                        String html = " ";
                        
                       html = html +"     <div> ";
           html = html +"    <table style=\"width: 100%\">";
           html = html +"        <tr>";
           html = html +"            <td align=\"center\">";
           html = html +"                <table style=\"width: 600px\">";
           html = html +"                    <tr>";
            html = html +"                       <td colspan=\"2\" align=\"center\">";
              html = html +"                         <div>";
            html = html +"                               <h4>RECAUDACIÓN TRÁMITES ATM</h4>";
               html = html +"                        </div>";
               html = html +"                        <div>";
               html = html +"                            <h4>RUC 0968595620001</h4>";
               html = html +"                        </div>";
               html = html +"                        <div style=\"font-size: 17px; font-weight: bold\">COMPROBANTE DE INGRESO A CAJA</div>";
               html = html +"                        <br />";
              html = html +"                     </td>";
               html = html +"                </tr>";
              html = html +"                 <tr>";
               html = html +"                    <td>";
              html = html +"                         <div style=\"font-size: 15px; font-weight: bold\">Fecha/Hora</div>";
                  html = html +"                 </td>";
                  html = html +"                 <td>";
                 html = html +"                      <div style=\"font-size: 15px\">";
                 html = html +"  "+val[0];
                 html = html +"                      </div>";
               html = html +"                    </td>";
               html = html +"                </tr>";
               html = html +"                <tr>";
                html = html +"                   <td>";
                html = html +"                       <div style=\"font-size: 15px; font-weight: bold\">Código de Transacción</div>";
                html = html +"                   </td>";
                html = html +"                   <td>";
                 html = html +"                      <div style=\"font-size: 15px\">";
                 html = html +"  "+val[1];
                  html = html +"                     </div>";
                  html = html +"                 </td>";
                 html = html +"              </tr>";
                  html = html +"             <tr>";
                  html = html +"                 <td>";
                    html = html +"                   <div style=\"font-size: 15px; font-weight: bold\">Nombre</div>";
                   html = html +"                </td>";
                   html = html +"                <td>";
                   html = html +"                    <div style=\"font-size: 15px\">";
                   html = html +"  "+val[2];
                    html = html +"                   </div>";
                    html = html +"               </td>";
                    html = html +"           </tr>";
                     html = html +"          <tr>";
                     html = html +"              <td>";
                     html = html +"                  <div style=\"font-size: 15px; font-weight: bold\">Cedula</div>";
                     html = html +"              </td>";
                     html = html +"              <td>";
                      html = html +"                 <div style=\"font-size: 15px\">";
                      html = html +"  "+val[3];
                      html = html +"                 </div>";
                      html = html +"             </td>";
                      html = html +"         </tr>";
                      html = html +"         <tr>";
                     html = html +"              <td>";
                     html = html +"                  <div style=\"font-size: 15px; font-weight: bold\">Trámite</div>";
                     html = html +"              </td>";
                       html = html +"            <td>";
                       html = html +"                <div style=\"font-size: 15px\">";
                       html = html +"  "+val[4];
                     html = html +"                  </div>";
                     html = html +"              </td>";
                     html = html +"          </tr>";
                      html = html +"         <tr>";
                     html = html +"              <td>";
                      html = html +"                 <div style=\"font-size: 16px; font-weight: bold\">Valor</div>";
                     html = html +"              </td>";
                     html = html +"              <td>";
                      html = html +"                 <div style=\"font-size: 15px\">";
                       html = html +"  "+val[5];
                       html = html +"                </div>";
                      html = html +"             </td>";
                      html = html +"         </tr>";
                     html = html +"         <tr>";
                     html = html +"              <td>";
                      html = html +"                 <div style=\"font-size: 16px; font-weight: bold\">Tipo de Pago</div>";
                     html = html +"              </td>";
                     html = html +"              <td>";
                      html = html +"                 <div style=\"font-size: 15px\">";
                       html = html +"  "+val[6];
                       html = html +"                </div>";
                      html = html +"             </td>";
                      html = html +"         </tr>";
                       html = html +"        <tr>";
                        html = html +"           <td>";
                       html = html +"                <div style=\"font-size: 15px; font-weight: bold\">Usuario</div>";
                        html = html +"           </td>";
                      html = html +"             <td>";
                       html = html +"                <div style=\"font-size: 15px\">";
                       html = html +"  "+val[7];
                       html = html +"                </div>";
                       html = html +"            </td>";
                         html = html +"      </tr>";
                        html = html +"       <tr>";
                        html = html +"           <td>";
                          html = html +"             <div style=\"font-size: 15px; font-weight: bold\">Medio de Pago</div>";
                          html = html +"         </td>";
                           html = html +"        <td>";
                           html = html +"            <div style=\"font-size: 15px\">Tarjeta de Crédito</div>";
                          html = html +"         </td>";
                          html = html +"     </tr>";
                          html = html +"     <tr>";
                          html = html +"         <td>";
                         html = html +"              <div style=\"font-size: 15px; font-weight: bold\">Número de Autorización</div>";
                         html = html +"          </td>";
                         html = html +"          <td>";
                         html = html +"              <div style=\"font-size: 15px\">";
                         html = html +"  "+val[8];
                          html = html +"             </div>";
                          html = html +"         </td>";
                          html = html +"     </tr>";
                           html = html +"    <tr>";
                           html = html +"        <td>";
                           html = html +"            <div style=\"font-size: 15px; font-weight: bold\">Tipo de Crédito</div>";
                           html = html +"        </td>";
                           html = html +"        <td>";
                            html = html +"           <div style=\"font-size: 15px\">Diferido con Interés</div>";
                           html = html +"        </td>";
                           html = html +"    </tr>";
                           html = html +"    <tr>";
                           html = html +"        <td>";
                            html = html +"           <div style=\"font-size: 15px; font-weight: bold\">Recibo de Caja</div>";
                            html = html +"       </td>";
                             html = html +"      <td>";
                             html = html +"          <div style=\"font-size: 15px\">";
                              html = html +"  "+val[9];
                              html = html +"         </div>";
                             html = html +"      </td>";
                           html = html +"   </tr>";
                            html = html +"   <tr>";
                             html = html +"      <td>";
                             html = html +"          <div style=\"font-size: 15px; font-weight: bold\">Estado</div>";
                            html = html +"       </td>";
                            html = html +"       <td>";
                            html = html +"           <div style=\"font-size: 15px\">Procesada</div>";
                            html = html +"       </td>";
                           html = html +"    </tr>";
                         html = html +"  </table>";
                   html = html +"    </td>";
                 html = html +"  </tr>";
            html = html +"   </table>";
           html = html +"    <br />            <br />            <br /> ";
                         html = html +" </div>  ";
                        MimeBodyPart htmlPart = new MimeBodyPart();
                        MimeMultipart multiParte = new MimeMultipart();
                        
                        htmlPart.setContent( html, "text/html; charset=utf-8" );
                        
                        multiParte.addBodyPart( htmlPart );
                        message.setContent( multiParte );
                       
                        /*
                        BodyPart texto = new MimeBodyPart();
                        texto.setText("Listado de OTT ");
                       
                        /*
                        BodyPart adjunto = new MimeBodyPart();
                        adjunto.setDataHandler(new DataHandler(new FileDataSource("d:/citacion/Listado_OTT.xls")));
                        adjunto.setFileName("Listado_OTT.xls");

                        
                        MimeMultipart multiParte = new MimeMultipart();
                        multiParte.addBodyPart(texto);
                        multiParte.addBodyPart(adjunto);
                        message.setContent(multiParte);
                        */
                        
			Transport t = session.getTransport("smtp");
                        t.connect((String)properties.get("mail.smtp.user"), "Epmtg2078**A");
                        //t.connect((String)properties.get("mail.smtp.user"), "Pa$$w0rdnefertitis");
			//t.connect((String)properties.get("mail.smtp.user"), "Ne5837#jvbti!!");
			t.sendMessage(message, message.getAllRecipients());
                        
			t.close();
                        
                        return "1";
		}catch (MessagingException me){
                        //Aqui se deberia o mostrar un mensaje de error o en lugar
                        //de no hacer nada con la excepcion, lanzarla para que el modulo
                        //superior la capture y avise al usuario con un popup, por ejemplo.
			return me.getMessage().toString();
		}
		
	}

    
}
