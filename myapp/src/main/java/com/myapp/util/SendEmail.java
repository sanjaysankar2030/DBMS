package com.myapp.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

/**
 * SendEmail.java
 * ---------------
 * Sends HTML emails via Gmail SMTP.
 * ✅ Replace FROM_EMAIL and EMAIL_PASSWORD with your Gmail + App Password.
 *    Generate App Password at: https://myaccount.google.com/apppasswords
 */
public class SendEmail {

    private static final String FROM_EMAIL     = "youremail@gmail.com"; // ← your Gmail
    private static final String EMAIL_PASSWORD = "your-app-password";   // ← 16-char App Password

    public static void send(String toEmail, String subject, String body)
            throws MessagingException {

        Properties props = new Properties();
        props.put("mail.smtp.auth",            "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host",            "smtp.gmail.com");
        props.put("mail.smtp.port",            "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, EMAIL_PASSWORD);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM_EMAIL));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        message.setSubject(subject);
        message.setContent(body, "text/html; charset=utf-8");

        Transport.send(message);
        System.out.println("✅ Email sent to: " + toEmail);
    }
}
