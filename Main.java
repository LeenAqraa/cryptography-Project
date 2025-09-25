package Leen;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import jakarta.mail.MessagingException;

public class Main {

	public static void main(String[] args) throws IOException, MessagingException {
		Scanner scanner = new Scanner(System.in);
		int algorithm = 0;

		do {

//		لارسال الايميل 
           String to = "leenaqraa1234@gmail.com";
           String emailmessage = "نص الرساله";

           Email emailService = new Email();
          
               emailService.sendEmail(to, emailmessage);
          
//الارسال على رقم اجوال 
//			 SmsService.sendSms("0594232250","لرساله");

			// ادخل رقم الالجوريثم
			System.out.println("Choose algorithm:");
			System.out.println("1. Shift Cipher");
			System.out.println("2. Playfair Cipher");
			System.out.println("3. Hill Cipher 2*2");
			System.out.println("4. Hill Cipher 3*3");
			System.out.println("5. Enhanced Shift Cipher");
			System.out.println("6. Statistical Analysis Attack");
			algorithm = scanner.nextInt();
			if (algorithm == 6) {
				Statistical_Analysis_Attack.management();
				break;

			}

			// اختيار التشفير أو فك التشفير
			System.out.println("Please Enter 1 or 2:");
			System.out.println("1. Encryption");
			System.out.println("2. Decryption");
			int encOrDec = scanner.nextInt();

			System.out.println("Please Enter 1 or 2:");
			System.out.println("1. From File");
			System.out.println("2. From Console");
			int fileOrConsole = scanner.nextInt();
			 scanner.nextLine();

			String message = "";
			if (fileOrConsole == 1) {
				System.out.println("Please Enter Enter file name:");
				String fileName = scanner.next();
				File f = new File(fileName);
				message = FileManagement.ReadFromfile(f);
			} else if (fileOrConsole == 2) {
				System.out.println("Please Enter Enter text:");
				message = scanner.nextLine();
			}

			// اختيار المفتاح أو السيد
			System.out.println("Please Enter 1 or 2:");
			System.out.println("1. Use Key");
			System.out.println("2. Use Seed");
			int key = scanner.nextInt();

			switch (algorithm) {
			case 1: // Shift Cipher
				if (encOrDec == 1) {
					Shift_Cipher Shift_Cipher = new Shift_Cipher();
					Shift_Cipher.encryptShiftCipher(message, key);

				} else {
					Shift_Cipher Shift_Cipher = new Shift_Cipher();
					Shift_Cipher.decryptShiftCipher(message, key);
				}
				break;
			case 2: // Playfair Cipher
				if (encOrDec == 1) {
					Playfair_Cipher Playfair_Cipher = new Playfair_Cipher();
					Playfair_Cipher.encryption_Playfair(message, key);
				} else {
					Playfair_Cipher Playfair_Cipher = new Playfair_Cipher();
					Playfair_Cipher.decryption_Playfair(message, key);
				}
				break;
			case 3: // Hill_Cipher
				if (encOrDec == 1) {
					Hill_Cipher Hill_Cipher = new Hill_Cipher();
					Hill_Cipher.encryption_HillCipher(message, key);
				} else {
					Hill_Cipher Hill_Cipher = new Hill_Cipher();
					Hill_Cipher.decryption_HillCipher(message, key);
				}
				break;

			case 4: // Hill_Cipher
				if (encOrDec == 1) {
					Hill_Cipher_3x3 Hill_Cipher_3x3 = new Hill_Cipher_3x3();
					Hill_Cipher_3x3.encryption_HillCipher(message, key);
				} else {
					Hill_Cipher_3x3 Hill_Cipher_3x3 = new Hill_Cipher_3x3();
					Hill_Cipher_3x3.decryption_HillCipher(message, key);
				}
				break;

			case 5: // Enhanced Shift Cipher
				if (encOrDec == 1) {
					Enhanced_Shift_Cipher Enhanced_Shift_Cipher = new Enhanced_Shift_Cipher();
					Enhanced_Shift_Cipher.encryption_ShiftCipher(message, key);

				} else {
					Enhanced_Shift_Cipher Enhanced_Shift_Cipher = new Enhanced_Shift_Cipher();
					Enhanced_Shift_Cipher.decryption_ShiftCipher(message, key);
				}
				break;
			default:
				System.out.println("Invalid algorithm .");
			}

		} while (algorithm != 7);

		scanner.close();
	}

}
