package com.ems.util;

import java.util.Properties;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailSender {
	private static final String HOST     = "smtp.gmail.com";
    private static final String PORT     = "587";
    private static final String FROM     = "your_email@your_company.com";
    private static final String PASSWORD = "your_app_password";
    
    private static Session getSession() {
    	return Session.getInstance(getProperties(), new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM, PASSWORD);
            }
        });
    }
    
    private static Properties getProperties() {
    	Properties props = new Properties();
        props.put("mail.smtp.host",            	HOST);
        props.put("mail.smtp.ssl.trust", 		HOST);
        props.put("mail.smtp.port",            	PORT);
        props.put("mail.smtp.auth",            	"true");
        props.put("mail.smtp.starttls.enable", 	"true");
        return props;
    }
    
    public static void sendEmail(String toEmail, String subject, String body) {
        try {
            MimeMessage msg = new MimeMessage(getSession());
            msg.setFrom(new InternetAddress(FROM));
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
            msg.setSubject(subject);
            msg.setText(body);
            
            Transport.send(msg);
            
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
