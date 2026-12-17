package com.practice.file_task;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class FileTask {

	public static void main(String[] args) {

		File mainDir = new File("D:\\Diksha");
		mainDir.mkdirs();

//		Directory Country
		File countryDir = new File("D:\\Diksha\\Country");
		countryDir.mkdirs();

		File file1 = new File(countryDir, "India.txt");
		File file2 = new File(countryDir, "Japan.txt");
		File file3 = new File(countryDir, "USA.txt");

//		Directory Flower
		File flowerDir = new File("D:\\Diksha\\Flower");
		flowerDir.mkdirs();

		File file4 = new File(flowerDir, "Lotus.txt");
		File file5 = new File(flowerDir, "Lilly.txt");
		File file6 = new File(flowerDir, "Rose.txt");

		try {
			file1.createNewFile();
			file2.createNewFile();
			file3.createNewFile();

			FileWriter fileWriter = new FileWriter(file1);
			fileWriter.write("Capital: New Delhi\nCurrency: Rupee\nOfficial Language: Hindi");
			fileWriter.close();

			FileWriter fileWriter2 = new FileWriter(file2);
			fileWriter2.write("Capital: Tokyo\nCurrency: Japanese Yen\nOfficial Language: Japanese");
			fileWriter2.close();

			FileWriter fileWriter3 = new FileWriter(file3);
			fileWriter3.write("Capital: Washington, D.C.\nCurrency: US Dollar\nMain Language: English");
			fileWriter3.close();

			file4.createNewFile();
			file5.createNewFile();
			file6.createNewFile();

			FileWriter fileWriter4 = new FileWriter(file4);
			fileWriter4.write("Color: Pink");
			fileWriter4.close();

			FileWriter fileWriter5 = new FileWriter(file5);
			fileWriter5.write("Color: White");
			fileWriter5.close();

			FileWriter fileWriter6 = new FileWriter(file6);
			fileWriter6.write("Color: Red");
			fileWriter6.close();

//			1. Directory Result
			File result = new File("D:\\Diksha\\Result");
			result.mkdirs();

//			2. Copy India.txt into Result Directory
			File indiaCopy = new File(result, "India.txt");

			FileInputStream fis = new FileInputStream(file1);
			FileOutputStream fos = new FileOutputStream(indiaCopy);

			int data;
			while ((data = fis.read()) != -1) {
				fos.write(data);
			}
			fis.close();
			fos.close();

//			3. Create MyFlower File
			File myFlower = new File(result, "MyFlower.txt");
			myFlower.createNewFile();

//			4. Copy Rose.txt Data into MyFlower
			FileInputStream fis2 = new FileInputStream(file6);
			FileOutputStream fos2 = new FileOutputStream(myFlower);

			int data2;
			while ((data2 = fis2.read()) != -1) {
				fos2.write(data2);
			}

			fis2.close();
			fos2.close();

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
