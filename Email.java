package Leen;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class Email {
	/*
	 * المصادر https://www.baeldung.com/java-email
	 * https://github.com/jakartaee/mail-api
	 * https://mvnrepository.com/artifact/jakarta.mail/jakarta.mail-api
	 * https://mvnrepository.com/artifact/com.sun.activation/jakarta.activation/2.0.
	 * 1
	 * 
	 */
	private final String senderEmail;
	private final String appPassword;

	public Email() {
		this.senderEmail = "leencyber92@gmail.com";

		this.appPassword = "dnpk ycce amcu phkg";
		;
	}

	public void sendEmail(String recipientEmail, String messageText) throws MessagingException {
		Properties prop = new Properties();
		prop.put("mail.smtp.auth", "true");
		prop.put("mail.smtp.starttls.enable", "true");
		prop.put("mail.smtp.host", "smtp.gmail.com");
		prop.put("mail.smtp.port", "587");
		prop.put("mail.smtp.ssl.trust", "smtp.gmail.com");

		Session session = Session.getInstance(prop, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(senderEmail, appPassword);
			}
		});

		Message message = new MimeMessage(session);
		message.setFrom(new InternetAddress(senderEmail));
		message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
		message.setSubject("cryptography ");

		MimeBodyPart mimeBodyPart = new MimeBodyPart();
		mimeBodyPart.setContent(messageText, "text/html; charset=utf-8");

		Multipart multipart = new MimeMultipart();
		multipart.addBodyPart(mimeBodyPart);
		message.setContent(multipart);

		Transport.send(message);
	}

}
