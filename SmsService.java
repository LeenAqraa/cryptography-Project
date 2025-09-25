package Leen;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;
import java.util.Scanner;

public class SmsService {
	/*
	 * المصادر https://dashboard.clicksend.com/home
	 * https://github.com/ClickSend/clicksend-java
	 * https://blog.clicksend.com/sms-java-spring-boot/
	 */
	private final String username;
	private final String apiKey;

	public SmsService(String username, String apiKey) {
		this.username = "Leen_12345";
		this.apiKey = "83CBE9BE-A32D-119A-D76E-62FC5E6C7C05";
	}

	public static void sendSms(String toPhoneNumber, String message) {
		try {
			URL url = new URL("https://rest.clicksend.com/v3/sms/send");
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();

			conn.setRequestMethod("POST");
			conn.setDoOutput(true);
			conn.setRequestProperty("Authorization",
					"Basic " + Base64.getEncoder().encodeToString(("LeenAqraa"+ ":" + "E6A7E345-48EB-5D22-92D8-003407D69904").getBytes()));
			conn.setRequestProperty("Content-Type", "application/json");

			String jsonPayload = String.format(
					"{ \"messages\": [{ \"source\": \"java\", \"body\": \"%s\", \"to\": \"%s\" }] }", message,
					toPhoneNumber);

			OutputStream os = conn.getOutputStream();
			os.write(jsonPayload.getBytes());
			os.flush();

			int responseCode = conn.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			Scanner scanner = new Scanner(conn.getInputStream());
			while (scanner.hasNextLine()) {
				System.out.println(scanner.nextLine());
			}
			scanner.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}