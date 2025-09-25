package Leen;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import jakarta.mail.MessagingException;

public class Statistical_Analysis_Attack {

	public static void management() throws IOException, MessagingException {
		Scanner scan = new Scanner(System.in);

		System.out.println("Choose operation:");
		System.out.println("1. Brute Force Attack");
		System.out.println("2. Statistical Analysis ");
		int b_OR_s = scan.nextInt();
		scan.nextLine();

		System.out.println("Enter cipher text:");
		String s = scan.nextLine();

		if (b_OR_s == 1) {
			Burte_Force(s);
		} else if (b_OR_s == 2) {
			Monoalphabetic Monoalphabetic = new Monoalphabetic();
			Monoalphabetic.Shift(s.toLowerCase());
		}

		Main.main(null);
	}

	public static void shift(String message, int key) throws IOException {
		message = message.toLowerCase();
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (Character.isLetter(message.charAt(i))) {
				PlainText = PlainText + message.charAt(i);
			}
		}
		PlainText = PlainText.toLowerCase();
		StringBuilder dec_text = new StringBuilder();
		for (int i = 0; i < PlainText.length(); i++) {

			int value = PlainText.charAt(i) - 'a';

			int enc = mod(value - key);
			char latter = (char) ('a' + enc);

			dec_text.append(latter);
		}

		System.out.println(key + " :" + dec_text.toString());
	}

	public static int mod(int i) {
		int mod = i % 26;
		while (mod < 0) {
			mod += 26;
		}
		return mod;
	}

	public static void Burte_Force(String text) throws IOException {

		for (int i = 1; i < 26; i++) {
			shift(text, i);

		}
	}

}
