package co.sena.cimm.adso.saludboyaca.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class EmailService {
    public void enviarCodigoOTP(String destinatario, String codigo) throws MessagingException {
        // Configuración de servidor SMTP (Ejemplo con Gmail)
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        final String miCorreo = "marianagom333@gmail.com";
        final String miClave = "gxtr uojx clxt embo";

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(miCorreo, miClave);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(miCorreo));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
        message.setSubject("Código de Seguridad - SaludBoyacá");
        message.setText("Su código de acceso es: " + codigo + "\nExpira en 5 minutos.");

        Transport.send(message);
    }
}