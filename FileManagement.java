package Leen;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileManagement {

	public static String ReadFromfile(File f) throws IOException {
		if (!f.exists()) {
			f.createNewFile();
		}

		Scanner scan = new Scanner(f);
		StringBuilder str = new StringBuilder();
		while (scan.hasNextLine()) {

			String Line = scan.nextLine();

			str.append(Line);

		}
		scan.close();
		return str.toString();
	}

	public static void Write(String str, File f) throws IOException {
		if (!f.exists()) {
			f.createNewFile();
		}
		PrintWriter w = new PrintWriter(f);
		w.write(str);
		w.close();

	}

}
