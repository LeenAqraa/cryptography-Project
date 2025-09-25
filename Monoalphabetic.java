package Leen;

import java.util.ArrayList;

public class Monoalphabetic {

	public static int countLatters(String data) {

		data = data.toLowerCase();
		int count = 0;
		for (int i = 0; i < data.length(); i++) {
			if (Character.isLetter(data.charAt(i))) {
				count++;
			}
		}
		return count;
	}

	public static char MaxLatter(String message) {

		message = message.toLowerCase();
		String data = "";
		for (int i = 0; i < message.length(); i++) {
			if (message.charAt(i) != ' ') {
				data = data + message.charAt(i);
			}
		}
		ArrayList<String> latters = new ArrayList<>();
		double Maxper = 0;
		char max = 'a';
		for (int i = 0; i < data.length(); i++) {
			char Char = data.charAt(i);

			if (i != data.indexOf(Char)) {// مشان نتاكد انه اولمره بنمرق على الحرف
				continue;
			}

			int count = 0;
			for (int j = 0; j < data.length(); j++) {

				if (latters.contains(String.valueOf(Char))) {
					latters.add(String.valueOf(Char));

				}
				if (data.charAt(j) == Char) {
					count++;

				}
			}
			double per = ((double) count / countLatters(data)) * 100;

			if (Maxper < per) {
				Maxper = per;
				max = Char;
			}

		}

		return max;
	}

	public static int mod(int i) {
		int mod = i % 26;
		while (mod < 0) {
			mod = mod + 26;
		}
		return mod;
	}

	public static void Shift(String data) {
		int key = key(MaxLatter(data));
		StringBuilder st = new StringBuilder();
		data = data.toLowerCase();

		String shifttext = "";
		for (int i = 0; i < data.length(); i++) {
			if (data.charAt(i) != ' ') {
				shifttext = shifttext + data.charAt(i);
			}
		}

		for (int i = 0; i < shifttext.length(); i++) {
			char dec = (char) ('a' + mod(shifttext.charAt(i) - 'a' - key));
			st.append(dec);
		}
		System.out.println(st.toString());
	}

	public static int key(char ch) {

		char temp = 'e';
		int key = 0;
		if ('e' > ch) {

			key = mod(temp - ch);
		} else if ('e' < ch) {
			key = mod(ch - temp);
		}

		return key;

	}

}
