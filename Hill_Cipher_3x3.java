package Leen;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import jakarta.mail.MessagingException;

public class Hill_Cipher_3x3 {

	public String keyManagement(int keyOrSeed) {
		Scanner scanner = new Scanner(System.in);
		String key = "";
		if (keyOrSeed == 1) {
			System.out.println("Please Enter key (the key must be 9 letters):");
			key = scanner.next();
			if (key.length() != 9) {
				System.out.println("invalid key");
				return null;
			}
		} else if (keyOrSeed == 2) {
			System.out.println("Please Enter seed(must be integer number):");
			int seed = scanner.nextInt();
			Random r = new Random(seed);
			for (int i = 0; i < 9; i++) {
				key = key + (char) ('a' + r.nextInt(26));
			}
		}
		// System.out.println(key);
//		SmsService.sendSms("0594232250",key);
		return key;
	}

// اراي ليست يوجد فيها الاحرف
	public static ArrayList<Character> Array() {
		ArrayList<Character> arr = new ArrayList<>();
		for (int i = 0; i < 26; i++) {
			arr.add((char) ('a' + i));
		}
		return arr;
	}

	public static int[][] keyToMatrix(String key, ArrayList<Character> arr) {
		key = key.toLowerCase();
		int[][] matrix = new int[3][3];
		int index = 0;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				matrix[i][j] = arr.indexOf(key.charAt(index));
				index++;
			}
		}
		return matrix;
	}

	public static int[] DataProcessing(String data, ArrayList<Character> arr) {
		data = data.toLowerCase();
		int[] vector = new int[3];
		for (int i = 0; i < 3; i++) {
			vector[i] = arr.indexOf(data.charAt(i));
		}
		return vector;
	}

	public int mod(int num) {
		int mod = num % 26;
		while (mod < 0) {
			mod = mod + 26;
		}

		return mod;

	}

	public void encryption_HillCipher(String message, int key) throws IOException {
		String Key = keyManagement(key);
		int[][] newkey = keyToMatrix(Key, Array());
		StringBuilder cipher = new StringBuilder();

		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}
		PlainText = PlainText.toLowerCase();

		while (!PlainText.isEmpty()) {
			if (PlainText.length() == 2) {
				PlainText = PlainText + 'x';
			} else if (PlainText.length() == 1) {
				PlainText = PlainText + "xx";
			}
			String data = PlainText.charAt(0) + "" + PlainText.charAt(1) + "" + PlainText.charAt(2);

			int[] p = DataProcessing(data, Array()); // تحويل كل ثلث حروف الى ماتريكس
			int[] m = new int[newkey.length];// تخزين نتيجة ضرب الكي مع النص
			for (int i = 0; i < 3; i++) {
				m[i] = 0;
				for (int j = 0; j < 3; j++) {
					m[i] = m[i] + newkey[i][j] * p[j];
				}
				m[i] = mod(m[i]);
				String ch = String.valueOf(Array().get(m[i]));
				cipher.append(ch);
				;
			}
			PlainText = PlainText.substring(3);
		}

		System.out.println(cipher.toString());
		File f = new File("Hill_Cipher_3x3.txt");
		f.createNewFile();
		FileManagement.Write(cipher.toString(), f);
	}

	public int[][] inverse(int[][] key) {
		int det = mod(key[0][0] * (key[1][1] * key[2][2] - key[1][2] * key[2][1])
				- key[0][1] * (key[1][0] * key[2][2] - key[1][2] * key[2][0])
				+ key[0][2] * (key[1][0] * key[2][1] - key[1][1] * key[2][0]));

		int invers = -1;
		for (int i = 0; i < 26; i++) {
			if (mod(det * i) == 1) {
				invers = i;
				break;
			}
		}

		if (invers == -1) {
			System.out.println("Key matrix determinant does not have modular multiplicative inverse");
		}

		int[][] adj = new int[key.length][key.length];

		adj[0][0] = mod(key[1][1] * key[2][2] - key[1][2] * key[2][1]);
		adj[0][1] = mod(-(key[1][0] * key[2][2] - key[1][2] * key[2][0]));
		adj[0][2] = mod(key[1][0] * key[2][1] - key[1][1] * key[2][0]);

		adj[1][0] = mod(-(key[0][1] * key[2][2] - key[0][2] * key[2][1]));
		adj[1][1] = mod(key[0][0] * key[2][2] - key[0][2] * key[2][0]);
		adj[1][2] = mod(-(key[0][0] * key[2][1] - key[0][1] * key[2][0]));

		adj[2][0] = mod(key[0][1] * key[1][2] - key[0][2] * key[1][1]);
		adj[2][1] = mod(-(key[0][0] * key[1][2] - key[0][2] * key[1][0]));
		adj[2][2] = mod(key[0][0] * key[1][1] - key[0][1] * key[1][0]);

		int[][] finalMatrix = new int[3][3];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				finalMatrix[i][j] = mod(adj[j][i] * invers);
			}
		}

		return finalMatrix;
	}

	public void decryption_HillCipher(String message, int key) throws IOException, MessagingException {
		String Key = keyManagement(key);
		int[][] newkey = inverse(keyToMatrix(Key, Array()));
		StringBuilder cipher = new StringBuilder();

		String CipherText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				CipherText = CipherText + message.charAt(i);
			}
		}
		CipherText = CipherText.toLowerCase();

		while (!CipherText.isEmpty()) {
			if (CipherText.length() == 1) {
				CipherText = CipherText + 'x';
			}
			String data = CipherText.charAt(0) + "" + CipherText.charAt(1) + "" + CipherText.charAt(2);

			int[] p = DataProcessing(data, Array());
			int[] m = new int[newkey.length];
			for (int i = 0; i < 3; i++) {
				m[i] = 0;
				for (int j = 0; j < 3; j++) {
					m[i] = m[i] + newkey[i][j] * p[j];
				}
				m[i] = mod(m[i]);
				String ch = String.valueOf(Array().get(m[i]));
				cipher.append(ch);
				;
			}
			CipherText = CipherText.substring(3);
		}

		System.out.println(cipher.toString());
		File f = new File("Hill_Plain_3x3.txt");
		f.createNewFile();
//		 String to = "leenaqraa1234@gmail.com";
//         String emailmessage =cipher.toString();
//
//         Email emailService = new Email();
//        
//             emailService.sendEmail("leenaqraa1234@gmail.com", cipher.toString());
		FileManagement.Write(cipher.toString(), f);
	}

}