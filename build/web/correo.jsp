
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.lang.String"%>
<%@page import="Payments.Correo"%>
<%@page import="javax.activation.DataSource"%>
<%@page import="javax.naming.InitialContext"%>


<%@ page import="java.util.*" %>
<%@ page import="java.io.*" %> 
<%@ page import="javax.servlet.ServletContext" %> 


<html>
        <%
            try {                
                
                    Date myDate =  new Date();
                    
                
                    String []valor = new String[10];
                   
                    valor[0] = "0.00"; //convenios  valor[0] = "37.50"; 7.00
                    valor[1] = "19.26"; //tramites  5.00
                    valor[2] = "6460306"; //idtramite 
                    valor[3] = "CED";
                    valor[4] = "0913267787";
                    valor[5] = "OLIVOMIELESFELIXRAFAEL";
                    valor[6] = "0920481439";
                    valor[7] = "PaulJAlvarez";
                    valor[8] = "mba.paul.alvarez@gmail.com";
                    valor[9] = "GRW8274";
                    session.setAttribute("ps_datospag", valor);
                    

                        Correo cor= new Correo();

                      String []valor2 = new String[11];
                      String respuesta2="alvarez";
                      String respuesta="{'id':'8ac7a4a0684b7fea01684d6a3fe52ad5','paymentType':'DB','paymentBrand':'VISA','amount':'19.26','currency':'USD','descriptor':'6668.4535.8833 ATM','merchantTransactionId':'transaction_6460302','result':{'code':'000.100.112','description':'Request successfully processed in 'Merchant in Connector Test Mode''},'resultDetails':{'ExtendedDescription':'Transaction succeeded','clearingInstituteName':'Datafast','AuthCode':'116200','ConnectorTxID1':'8ac7a4a0684b7fea01684d6a3fe52ad5','ReferenceNbr':'190114_000822','AcquirerResponse':'00_04VI'},'card':{'bin':'476942','binCountry':'EC','last4Digits':'0005','holder':'Erik Flores','expiryMonth':'12','expiryYear':'2020'},'customer':{'givenName':'OLIVO_MIELES_FELIX_RAFAEL','surname':'x','middleName':'x','merchantCustomerId':'760','phone':'000000','email':'mba.paul.alvarez@gmail.com','identificationDocType':'IDCARD','identificationDocId':'0913267787','ip':'192.168.0.1','browserFingerprint':{'value':'0400CIfeAe15Cx8Nf94lis1ztu5Divh068bwj+KXAj5ZL95od99tzinn5DuCYik1/3XjJDKnm1inogfDzVtcyt12kNed+trm4ecPjZ9ET08wP5DcUJf2lLqlr0nbtw2dg9JBTIBnmyVMxolQFgHbM6DSPvTiO59BM991Q3Xefa+YB7KRCB2VV4OJ3Eoc3pqKHd8qCjlU0y9oNd+sjcxpJiuDOyEioquMr6B3IAVTA3TmFfNzJxGFLwTACkxFXRiZcQcAnPGnG3CqgLln+4KLswTyWhDAstLN4US5V97h50/5jKuksZ+gFcc8afJe4q1UdrYzBY4wR2MiMzmg5dRbGWPI8GGv4RQQVRK6lU99UoH2xklCekBTdPPbOTwxBZ/p2YRaDwv+Ijo484i8xtWWoalTCMfOotfInFU7tLBZ8wZiTv9fq3bGwE2owAgmIRNtdCSbaMaplJ8UA1QK5aCX7hZ/kcu8bS/Q9WuXB2GDXcjpghm9klVFOw7EoYzV7IDBIIRtMP0qf58Wkq7z6D+YNUMLEU0GovD80m9vAH/pMSGNjG6EMkH9UJ2UFWE7VDaOZWB8qa/hqfVUHTkFORIQMTvjvL+jf1FcHmXZJpQYAFUrDlfSKRv/eHV3QiboXLuw9Lm6Lb5CvOkoe5LyXuKtVHa2M30kuisNKfQQdNymITnEQuUlL3DOwAl0hlzqeMmBCH/iM6m8KZlmvCP4ISVB1LVxzPhfflTR5XM9lcABhHdx+C/edkQFDysAsy0AH2WgO40osBx6w1tx0mMZz7HtmSQrKuHt39bvxE86eVaYJEF00M2dmwpFJMf4g3F1mYEHUzvhv9td92jqmdP2CkeWhCEPT1SAFu7g0I1zyeSmTmPvDtmeZWysG5GNVi4ixCeMzU55NYBu/nSSujAF/ImMsuY70u6HOYdWG7EoZqeIeCHbDJ27mIZGZKEKh7xUN0sYF8r08f8uCcC0xOD+DPTu5VIg0LGwyGrYPxylqe4HBoEj2tKVZKvVbnLdtf5sFXHIuYL7TKtGELjHU/LoEJcPkfxs7MovROPzWJvXmkm+6yCM8ZGuj+ZjwrlqzZrG5tR1sAugXAzAt5Bo7/hO7UPk16GdhEySIawZ/ZZAzHYe4OhMbNdGASpJ6ETmLY3bU6MyqFjGReUq1SjykT82CnNJdxqklZ2z3sQMsfVysC2ODMcwYCTnx/Hf5FzDPQjgcQmcY6YbS8Sher9jz8ZeEEHPc6ASbxv+PpDzuoNj2bgmK84+JhEE17xPvsMMFYDS9HZJgfWEEo1QEv4tzQlVCJCIQDuBDMYzX6Sq6i4fX7Ho5KFVJhrBpgPO6apaNoRwsgLJQOeSoMaeae0A+/OU0SQMwsRa3iYl0yq//Xhy3hbImwMqwQF5hnijD2SLhbY0qn5VE16JN3mqe3PhJllrRjLkmcdikw8sFQyifkFrZOK1Sce0g4hxKTY6hhpYaPjDgmp+GUQh43o8ayl5rj956XUktLxrgw=='}},'billing':{'street1':'Paul J Alvarez','country':'EC'},'shipping':{'street1':'0920481439','country':'EC'},'customParameters':{'SHOPPER_EndToEndIdentity':'13e73dede50572d4907fe20218606fc79871ae3d2a631c093453c3e18daa3c49','CTPE_DESCRIPTOR_TEMPLATE':'','1000000505_PD100406':'0081003007010391000401200000000000005100817913101052012000000001926053012000000000000'},'risk':{'score':'0','parameters':{'USER_DATA2':'ATM'}},'cart':{'items':[{'name':'Tramites','description':'Tramite','quantity':'1','price':'19.26'}]},'buildNumber':'251e1a21d1114bca31e8aabb35c13e508fa0dc78@2019-01-11 09:17:20 +0000','timestamp':'2019-01-14 17:30:39+0000','ndc':'1F0A79C3E7F7154FC5DF52011F1AA1F6.uat01-vm-tx04','recurring':{'numberOfInstallments':3}}";
                      String[] palabras = respuesta.split("'code':'");
                 //posicion = palabras.length;
                      respuesta2= palabras[palabras.length-1].substring(0, 11);
                      valor = (String[]) session.getAttribute("ps_datospag");
                      if (valor[1]!="0.00")
                          { 
                          valor2[0] = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").format(myDate); //convenios          
                          valor2[1] = "000"; //idtramite
                          valor2[2] = valor[5]; //Apellidos
                          valor2[3] = valor[4]; //cedula
                          valor2[4] = valor[2]; //tramite
                          valor2[5] = valor[1];
                          valor2[6] = "Convenios";
                          valor2[7] = valor[7]; //ide de pagina
                          valor2[8] =  "333";
                          valor2[9] = "2040"; //recibo
                          valor2[10] = valor[8]; //correo de pagina
                          out.println(cor.sendEmail(valor2));
                      }

                 out.println(cor.sendEmail(valor));
                
                return;
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error2:" + e.getMessage());
                  out.println("Error2:" + e.getMessage());
            }
        %>
    <body>

    </body>

</html>

