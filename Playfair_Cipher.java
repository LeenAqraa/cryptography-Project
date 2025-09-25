package Leen;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Playfair_Cipher {

	public String keyManagement(int keyOrSeed) {
		Scanner scanner = new Scanner(System.in);
		String key = "";
		if (keyOrSeed == 1) {
			System.out.println("Please Enter keyWord(key must be one word ):");
			key = scanner.next();

		} else if (keyOrSeed == 2) {
			System.out.println("Please Enter seed(seed must be one integer number):");
			int seed = scanner.nextInt();

			Random r = new Random(seed);

			for (int i = 0; i < 7; i++) {

				char c = (char) (r.nextInt(26) + 'a');
				key = key + c;

			}
			key = key.toLowerCase();
			System.out.println(key + "  Key");
		}

		// لمنع التكرار
		key = key.toLowerCase();
		String newKey = "";
		ArrayList<Character> arr = new ArrayList<>();
		for (int i = 0; i < key.length(); i++) {
			if (!arr.contains(key.charAt(i))) {
				arr.add(key.charAt(i));
				newKey = newKey + key.charAt(i);
			}

		}
		newKey = newKey.toLowerCase();
		newKey = newKey.replace('j', 'i');

		return newKey;

	}

	public static String[][] matrix(String Key) {

		ArrayList<Character> aToz = new ArrayList<>();

		for (int i = 0; i < 26; i++) {
			aToz.add((char) (i + 'a'));
		}

		for (int i = 0; i < Key.length(); i++) {
			char later = Key.charAt(i);

			if (aToz.contains(later)) {

				aToz.remove((Character) later);

			}

		}
		aToz.remove((Character) 'j');

		String[][] matrix = new String[5][5];
		int k = 0;
		int index = 0;

		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				if (k < Key.length()) {
					char currentchar = Key.charAt(k);

					matrix[i][j] = currentchar + "";

					k++;
				} else {
					char nextChar = aToz.get(index);

					matrix[i][j] = nextChar + "";

					index++;
				}
				System.out.print(matrix[i][j] + "\t");
			}
			System.out.println();
		}
		return matrix;
	}

	public void encryption_Playfair(String message, int key) throws IOException {
		message = message.toLowerCase();
		message = message.replace('j', 'i');
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}

		PlainText = PlainText.toLowerCase();
		String Key = keyManagement(key);
		String[][] matrix = matrix(Key);

		StringBuilder str = new StringBuilder();

		while (!PlainText.isEmpty()) {

			String ch1 = PlainText.charAt(0) + "";
			String ch2;

			if (PlainText.length() == 1) {
				ch2 = "x";
				PlainText = "";
			} else if (ch1.equals(PlainText.charAt(1) + "")) {
				ch2 = "x";
				PlainText = PlainText.substring(1);
			} else {
				ch2 = PlainText.charAt(1) + "";
				PlainText = PlainText.substring(2);
			}

			int row1 = 0;
			int col1 = 0;
			int row2 = 0;
			int col2 = 0;
			for (int i = 0; i < matrix.length; i++) {
				for (int j = 0; j < matrix.length; j++) {
					if (matrix[i][j].equals(ch1)) {
						row1 = i;
						col1 = j;

					}
					if (matrix[i][j].equals(ch2)) {
						row2 = i;

						col2 = j;

					}

				}
			}
			if (row1 == row2) {

				ch1 = matrix[row1][(col1 + 1) % 5];

				ch2 = matrix[row2][(col2 + 1) % 5];

			} else if (col1 == col2) {

				ch1 = matrix[(row1 + 1) % 5][col1];

				ch2 = matrix[(row2 + 1) % 5][col2];
			} else {
				ch1 = matrix[row1][col2];

				ch2 = matrix[row2][col1];
			}

			str.append(ch1).append(ch2);

		}
		System.out.println(str.toString());
		File f = new File("Playfair_cipher.txt");
		f.createNewFile();
		FileManagement.Write(str.toString(), f);

	}

	public void decryption_Playfair(String message, int key) throws IOException {
		message = message.toLowerCase();
		message = message.replace('j', 'i');
		String PlainText = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				PlainText = PlainText + message.charAt(i);
			}
		}

		PlainText = PlainText.toLowerCase();
		String Key = keyManagement(key);
		String[][] matrix = matrix(Key);

		StringBuilder str = new StringBuilder();

		while (!PlainText.isEmpty()) {

			String ch1 = PlainText.charAt(0) + "";
			String ch2;

			if (PlainText.length() == 1) {
				ch2 = "x";
				PlainText = "";
			} else if (ch1.equals(PlainText.charAt(1) + "")) {
				ch2 = "x";
				PlainText = PlainText.substring(1);
			} else {
				ch2 = PlainText.charAt(1) + "";
				PlainText = PlainText.substring(2);
			}

			int row1 = 0;
			int col1 = 0;
			int row2 = 0;
			int col2 = 0;
			for (int i = 0; i < matrix.length; i++) {
				for (int j = 0; j < matrix.length; j++) {
					if (matrix[i][j].equals(ch1)) {
						row1 = i;
						col1 = j;

					}
					if (matrix[i][j].equals(ch2)) {
						row2 = i;

						col2 = j;

					}

				}
			}
			if (row1 == row2) {

				ch1 = matrix[row1][(col1 ) % 5];

				ch2 = matrix[row2][(col2 ) % 5];

			} else if (col1 == col2) {

				ch1 = matrix[(row1 ) % 5][col1];

				ch2 = matrix[(row2 ) % 5][col2];
			} else {
				ch1 = matrix[row1][col2];

				ch2 = matrix[row2][col1];
			}

			str.append(ch1).append(ch2);

		}

		System.out.println(str.toString());
		File f = new File("Playfair_Plain.txt");
		f.createNewFile();
		FileManagement.Write(str.toString(), f);

	}
//monarchy

}
