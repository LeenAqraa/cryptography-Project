package Leen;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Hill_Cipher {

	public String keyManagement(int keyOrSeed) {
		Scanner scanner = new Scanner(System.in);
		String key = "";
		if (keyOrSeed == 1) {
			System.out.println("Please Enter key (the key must be 4 letters):");
			key = scanner.nextLine();

		} else if (keyOrSeed == 2) {
			System.out.println("Please Enter seed:");
			int seed = scanner.nextInt();

			Random r = new Random(seed);

			for (int i = 0; i < 4; i++) {
				int ra = r.nextInt(26);

				key = key + (char) (ra + 'a');
				System.out.println(key + "     oo");
			}

		}
		System.out.println(key);
		ArrayList<Integer> list = new ArrayList<>();

		return key;

	}

	public static ArrayList Array() {
		ArrayList<Character> arr = new ArrayList();
		for (int i = 0; i < 26; i++) {
			arr.add((char) ('a' + i));
		}
		return arr;
	}

	public static int[][] Keymanagment2(String key, ArrayList<Character> arr) {
		key = key.toLowerCase();
		int[][] matrix = new int[2][2];
		int index = 0;

		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				matrix[i][j] = arr.indexOf(key.charAt(index));
				index++;
			}
			System.out.println(" ");
		}

		return matrix;
	}

	public static int[] DataProcessing(String data, ArrayList<Character> arr) {
		data = data.toLowerCase();
		int[] matrix = new int[2];
		int index = 0;
		for (int i = 0; i < matrix.length; i++) {
			matrix[i] = arr.indexOf(data.charAt(index));
			index++;
		}

		return matrix;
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
		int newkey[][] = Keymanagment2(Key, Array());
		StringBuilder str = new StringBuilder();
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}
		PlainText = PlainText.toLowerCase();
		while (!PlainText.isEmpty()) {
			if (PlainText.length() == 1) {
				PlainText = PlainText + 'x';
			}
			String data = PlainText.charAt(0) + "" + PlainText.charAt(1);

			int[] p = DataProcessing(data, Array());

			int m[] = new int[newkey.length];
			int index = 0;

			for (int i = 0; i < newkey.length; i++) {
				for (int j = 0; j < newkey.length; j++) {

					m[index] = m[index] + newkey[i][j] * p[j];

				}
				index++;
				m[i] = mod(m[i]);
				String ch = String.valueOf(Array().get(m[i]));
				str.append(ch);
			}

			PlainText = PlainText.substring(2);

		}
		System.out.println(str.toString());
		File f = new File("Hill_Cipher.txt");
		f.createNewFile();
		FileManagement.Write(str.toString(), f);

	}

	public int[][] invers(int k[][]) {

		int det = ((k[0][0] * k[1][1]) - (k[0][1] * k[1][0]));
		det = mod(det);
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
		int M[][] = new int[k.length][k.length];

		M[0][0] = k[1][1] * invers;
		M[1][1] = k[0][0] * invers;
		M[0][1] = (-k[0][1]) * invers;
		M[1][0] = (-k[1][0]) * invers;

//		 System.out.println(M[0][0] + " " + M[0][1]);
//		System.out.println(M[1][0] + " " + M[1][1]);
		return M;
	}

	public void decryption_HillCipher(String message, int key) throws IOException {
		String Key = keyManagement(key);
		int newkey[][] = invers(Keymanagment2(Key, Array()));
		StringBuilder str = new StringBuilder();
		String cipherText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				cipherText = cipherText + message.charAt(i);
			}
		}
		cipherText = cipherText.toLowerCase();

		while (!cipherText.isEmpty()) {
			if (cipherText.length() == 1) {
				cipherText = cipherText + 'x';
			}
			String data = cipherText.charAt(0) + "" + cipherText.charAt(1);
			int c[] = DataProcessing(data, Array());
			int index = 0;
			int m[] = new int[newkey.length];
			for (int i = 0; i < newkey.length; i++) {
				for (int j = 0; j < newkey.length; j++) {
					m[index] = m[index] + newkey[i][j] * c[j];

				}
				index++;
				m[i] = mod(m[i]);

				String ch = String.valueOf(Array().get(m[i]));
				str.append(ch);
			}
			cipherText = cipherText.substring(2);

		}
		System.out.println(str.toString());
		File f = new File("Hill_Plain.txt");
		f.createNewFile();
		FileManagement.Write(str.toString(), f);

	}

}
