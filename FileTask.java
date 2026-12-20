package com.practice.file_task;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class FileTask {

	public static void main(String[] args) {

		String path = System.getProperty("user.home") + File.separator + "Diksha";
		File mainDir = new File(path);
		mainDir.mkdirs();

//		Directory Country
		File countryDir = new File(mainDir, "Country");
		countryDir.mkdirs();

		File file1 = new File(countryDir, "India.txt");
		File file2 = new File(countryDir, "Japan.txt");
		File file3 = new File(countryDir, "USA.txt");

//		Directory Flower
		File flowerDir = new File(mainDir, "Flower");
		flowerDir.mkdirs();

		File file4 = new File(flowerDir, "Lotus.txt");
		File file5 = new File(flowerDir, "Lilly.txt");
		File file6 = new File(flowerDir, "Rose.txt");

		try {
			try (FileWriter fileWriter = new FileWriter(file1);
					FileWriter fileWriter2 = new FileWriter(file2);
					FileWriter fileWriter3 = new FileWriter(file3);
					FileWriter fileWriter4 = new FileWriter(file4);
					FileWriter fileWriter5 = new FileWriter(file5);
					FileWriter fileWriter6 = new FileWriter(file6)) {

				fileWriter.write("Capital: New Delhi\nCurrency: Rupee\nOfficial Language: Hindi");

				fileWriter2.write("Capital: Tokyo\nCurrency: Japanese Yen\nOfficial Language: Japanese");

				fileWriter3.write("Capital: Washington, D.C.\nCurrency: US Dollar\nMain Language: English");

				fileWriter4.write("Color: Pink");

				fileWriter5.write("Color: White");

				fileWriter6.write("Color: Red");
			}

//			1. Directory Result
			File result = new File(mainDir, "Result");
			result.mkdirs();

//			2. Copy India.txt into Result Directory
			File indiaCopy = new File(result, "India.txt");

			try (FileInputStream fis = new FileInputStream(file1);
					FileOutputStream fos = new FileOutputStream(indiaCopy)) {

				byte[] buffer = new byte[1024];
				int bytesRead;

				while ((bytesRead = fis.read(buffer)) != -1) {
				    fos.write(buffer, 0, bytesRead);
				}
			}

//			3. Create MyFlower File
			File myFlower = new File(result, "MyFlower.txt");

//			4. Copy Rose.txt Data into MyFlower
			try (FileInputStream fis2 = new FileInputStream(file6);
					FileOutputStream fos2 = new FileOutputStream(myFlower)) {

				byte[] buffer2 = new byte[1024];
				int bytesRead2;

				while ((bytesRead2 = fis2.read(buffer2)) != -1) {
				    fos2.write(buffer2, 0, bytesRead2);
				}
			}

//			5. Move USA.txt into Result Directory
			File usaMove = new File(result, "USA.txt");
			boolean status = file3.renameTo(usaMove);
			if (status) {
				System.out.println("USA.txt Moved Successfully");
			} else {
				System.out.println("File Move Failed");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
