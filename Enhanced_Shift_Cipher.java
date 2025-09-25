package Leen;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Enhanced_Shift_Cipher {
	/*
	 * حسنت الشيفت عن طريق جعل المفتاح عبارة عن كلمات وكل كلمة يتم جمع قيمه الحروف
	 * الخاصه بها ويتم عمل الشيفت بمقدار قيمه جمع الحروف مثل leen aqraa l= 11 , e= 4
	 * , n=13 --->11+4+4+13 %26 = 6 first key a= 0 , q =16 , r = 17 ---> 0+16+17+0+0
	 * %26= 7 second key for example Plain text = hi h shift 6 letters - h-->n i
	 * shift 7 letters - i-->p
	 * 
	 * في حاله السيد يتم ادخال سيد لكل كلمة ويتم انتاج ثلث كلمات وكل كلمة عبارة عن
	 * خمس احرف
	 * 
	 */
	public ArrayList<Integer> keyManagement(int keyOrSeed) {
		Scanner scanner = new Scanner(System.in);
		String key = "";

		if (keyOrSeed == 1) {
			System.out.println("Please Enter key (key must be more than one Word):");
			key = scanner.nextLine().toLowerCase();

		} else if (keyOrSeed == 2) {
			for (int i = 1; i <= 3; i++) {
				System.out.println("Please Enter seed " + i + ":");
				int seed = scanner.nextInt();
				Random r = new Random(seed);

				for (int j = 0; j < 5; j++) {
					char c = (char) ('a' + r.nextInt(26));
					key += c;
				}
				key = key + " ";
			}
		}
		System.out.println(key);
		String[] words = key.split(" ");
		ArrayList<Integer> keys = new ArrayList<>();

		for (String word : words) {
			int newKey = 0;
			for (int i = 0; i < word.length(); i++) {
				char c = word.charAt(i);

				newKey = newKey + (c - 'a');

			}
			newKey = mod(newKey);
			keys.add(newKey);
		}
		return keys;
	}

	public static int mod(int num1) {
		int mod = num1 % 26;
		while (mod < 0) {
			mod = mod + 26;
		}
		return mod;
	}

	public void encryption_ShiftCipher(String message, int key) throws IOException {
		ArrayList<Integer> Key = keyManagement(key);
		message = message.toLowerCase();
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}
		StringBuilder Enc_text = new StringBuilder();
		int keyIndex = 0;
		for (int i = 0; i < PlainText.length(); i++) {

			int value = PlainText.charAt(i) - 'a';

			int enc = mod(value + Key.get(keyIndex));
			char latter = (char) ('a' + enc);
			keyIndex++;
			if (keyIndex >= Key.size()) {
				keyIndex = 0;
			}

			Enc_text.append((char) latter);
		}
		System.out.println(Enc_text.toString().toUpperCase());
		File f = new File("Enhanced_Shift_cipher.txt");
		f.createNewFile();
		FileManagement.Write(Enc_text.toString().toUpperCase(), f);

	}

	public void decryption_ShiftCipher(String message, int key) throws IOException {
		ArrayList<Integer> Key = keyManagement(key);
		message = message.toLowerCase();
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}
		StringBuilder Enc_text = new StringBuilder();
		int keyIndex = 0;
		for (int i = 0; i < PlainText.length(); i++) {

			int value = PlainText.charAt(i) - 'a';

			int enc = mod(value - Key.get(keyIndex));
			char latter = (char) ('a' + enc);
			keyIndex++;
			if (keyIndex >= Key.size()) {
				keyIndex = 0;
			}

			Enc_text.append((char) latter);
		}
		System.out.println(Enc_text.toString().toUpperCase());
		File f = new File("Enhanced_Shift_Plain.txt");
		f.createNewFile();
		FileManagement.Write(Enc_text.toString().toUpperCase(), f);

	}

}
