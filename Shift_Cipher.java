package Leen;

import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class Shift_Cipher {
	public int keyManagement(int keyOrSeed) {
		Scanner scanner = new Scanner(System.in);
		int key = 0;
		if (keyOrSeed == 1) {
			System.out.println("Please Enter key(key must be integer number):");
			key = scanner.nextInt();

		} else if (keyOrSeed == 2) {
			System.out.println("Please Enter seed(seed must be one integer number ):");
			key = scanner.nextInt();

			Random r = new Random(key);
			key = r.nextInt(26);
		}
		return key;

	}

	public static int mod(int num1) {
		int mod = num1 % 26;
		while (mod < 0) {
			mod = mod + 26;
		}
		return mod;
	}

	public void encryptShiftCipher(String message, int key) throws IOException {
		key = keyManagement(key);
		message = message.toLowerCase();
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}
		// System.out.println(PlainText + " ppppppppppppp");
		StringBuilder Enc_text = new StringBuilder();
		for (int i = 0; i < PlainText.length(); i++) {

			int value = PlainText.charAt(i) - 'a';

			int enc = mod(value + key);
			char latter = (char) ('a' + enc);

			Enc_text.append((char) latter);
		}
		System.out.println(Enc_text.toString().toUpperCase());
		File f = new File("Shift_cipher.txt");
		f.createNewFile();
		FileManagement.Write(Enc_text.toString().toUpperCase(), f);

	}

	public void decryptShiftCipher(String message, int key) throws IOException {

		key = keyManagement(key);
		message = message.toLowerCase();
		String CipherText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				CipherText = CipherText + message.charAt(i);
			}
		}
		StringBuilder Enc_text = new StringBuilder();
		for (int i = 0; i < CipherText.length(); i++) {

			int value = CipherText.charAt(i) - 'a';

			int dec = mod(value - key);
			char latter = (char) ('a' + dec);

			Enc_text.append((char) latter);
		}
		System.out.println(Enc_text.toString().toLowerCase());
		File f = new File("Shift_Plain.txt");
		f.createNewFile();
		FileManagement.Write(Enc_text.toString().toUpperCase(), f);

	}

}
