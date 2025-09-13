/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Payments;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.io.IOUtils;
//import javax.servlet.http.HttpServletRequest;

 
public class Logic {

    public Logic() {
    }

    public String request(String convenios, String tramite, String idtramite, String placa, String correo, String cedulat, String nombrest,
            String cedulaa, String nombresa) {
        try{
        URL url = new URL("https://oppwa.com/v1/checkouts");
        //https://test.oppwa.com/v1/checkouts

        //HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoInput(true);
        conn.setDoOutput(true);
        
        //String ipAddress =  request.getRemoteAddr();
        
        Float conv= Float.parseFloat(convenios);
        Float tram= Float.parseFloat(tramite);

        Float tmp= (Float.parseFloat(convenios) + Float.parseFloat(tramite));
        String monto = String.format("%.02f", tmp); 
        monto= monto.toString().replace(",", ".");
        String val= monto.replace(".", "");
        String concat ="000000";
        while ((concat.length()+ val.length())<12)
        {
            concat = concat+"0";
        }
        concat = concat + val;

        String respuesta = "";
        String mid="4100000011";//"1000000505";
        String tid="BP290595";//PD100406";
        //HttpServletRequest request;
        String data = ""
                + "authentication.userId=8ac9a4c76880083a01689b645c557711"//"authentication.userId=8a8294185a65bf5e015a6c8c728c0d95"
                + "&authentication.password=9ygJpC2NJW"//"&authentication.password=bfqGqwQ32X"
                + "&authentication.entityId=8ac9a4c76880083a01689b64af3c7715"//"&authentication.entityId=8ac7a4c96818d43101681a8ddef901b5"
                + "&amount=" + monto
                + "&currency=USD"
                + "&paymentType=DB"
                + "&customer.givenName="+nombrest.replace(" ", "_")
                + "&customer.middleName=-"
                + "&customer.surname=-"
                + "&customer.ip=10.9.4.1"
                + "&customer.merchantCustomerId="+placa.substring(placa.length()-3,placa.length())
                + "&merchantTransactionId=transaction_"+idtramite
                + "&customer.email="+correo
                + "&customer.identificationDocType=IDCARD"
                + "&customer.identificationDocId="+cedulat
                + "&customer.phone=000000"
                //+ "&customParameters[1000000505_PD100406]=0081003007010391000401200000000001205100817913101052012000000000200053012000000000100"
                + "&customParameters[1000000505_PD100406]=0081003007010391000401200000000000005100817913101052012"+concat+"053012000000000000"
                + "&customParameters[SHOPPER_interes]=1"
                + "&risk.parameters[USER_DATA2]=ATM"
                + "&shipping.street1="+cedulaa
                + "&billing.street1="+nombresa
                + "&shipping.country=EC"
                + "&billing.country=EC";
                //+ "&testMode=EXTERNAL";
   
                int cant=0;
                if (conv!=0)
                {
                    data = data
                        + "&cart.items["+cant+"].name=Convenios"   
                        + "&cart.items["+cant+"].description=Convenio"   
                        + "&cart.items["+cant+"].price="+convenios   
                        + "&cart.items["+cant+"].quantity=1"  ;
                    cant++;
                }
                
           
                
                if (tram!=0)
                {
                    data = data
                        + "&cart.items["+cant+"].name=Tramites"   
                        + "&cart.items["+cant+"].description=Tramite"   
                        + "&cart.items["+cant+"].price="+tramite   
                        + "&cart.items["+cant+"].quantity=1"  ;
                }
                

                

        /*
        
            Entity Id 8ac7a4c96818d43101681a8ddef901b5
            User ID 8a8294185a65bf5e015a6c8c728c0d95
            Password bfqGqwQ32X

            MID: 1000000505
            TID: PD100406

          String data = ""
                + "authentication.userId=8a829418533cf31d01533d06fd040748"
                + "&authentication.password=Xt7F22QENX"
                + "&authentication.entityId=8a829418533cf31d01533d06f2ee06fa"
                + "&amount=" + monto
                + "&currency=USD"
                + "&paymentType=DB"
                + "&customer.givenName=Paul2"
                + "&customer.middleName=Javier2"
                + "&customer.surname=Alvarez2"
                + "&customer.ip=192.168.0.1"
                + "&customer.merchantCustomerId=1001"
                + "&customer.merchantTransactionId=001"
                + "&customer.email=mba.paul.alvarez@gmail.com"
                + "&customer.identificationDocType=IDCARD"
                + "&customer.identificationDocId=0913376588"
                + "&customer.phone=0958988109"
                + "&shipping.street1=xxxxxx"
                + "&billing.street1=xxxxxxx"
                + "&shipping.country=EC"
                + "&billing.country=EC"
                + "&testmode=EXTERNAL"      
                + "&cart.items[0].name=Producto1"   
                + "&cart.items[0].description=DescripcionProducto1"   
                + "&cart.items[0].price="+monto   
                + "&cart.items[0].quantity=1"   
                + "&customParameters[1000000505_PD100406]= 00810030070103910 004012000000000000 05100817913101  052012000000000020 053012000000000000"
                ;
        */
        
        DataOutputStream wr = new DataOutputStream(conn.getOutputStream());
        wr.writeBytes(data);
        wr.flush();
        wr.close();
        int responseCode = conn.getResponseCode();
        InputStream is;

        if (responseCode >= 400) {
            is = conn.getErrorStream();
        } else {
            is = conn.getInputStream();
        }

        respuesta = IOUtils.toString(is);

        return respuesta;
        
       }catch(Exception ed)
        {
          return ed.getMessage();
        }
        //return is.toString();
    }

    public String requestc(String ids) throws IOException {
       
        URL url = new URL("https://oppwa.com/v1/checkouts/"+ids+"/payment" +"?authentication.userId=8ac9a4c76880083a01689b645c557711&authentication.password=9ygJpC2NJW&authentication.entityId=8ac9a4c76880083a01689b64af3c7715");
       //  URL url = new URL("https://oppwa.com/v1/checkouts/"+ids+"/payment" +"?authentication.userId=8a8294185a65bf5e015a6c8c728c0d95&authentication.password=bfqGqwQ32X&authentication.entityId=8ac7a4c96818d43101681a8ddef901b5");     
        //https://test.oppwa.com/v1/checkouts
   	HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        int responseCode = conn.getResponseCode();
        InputStream is;
        String respuesta = "";
        if (responseCode >= 400) {
            is = conn.getErrorStream();
        } else {
            is = conn.getInputStream();
        }
        respuesta= IOUtils.toString(is);
        return respuesta;

    }

}
