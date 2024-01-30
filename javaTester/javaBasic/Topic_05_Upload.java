package javaBasic;

import java.io.File;

public class Topic_05_Upload {
	static String[] fileNames = {"Coron.jpg", "ElNido.jpg", "SaiGon.jpg"};
	static String fullFileName = "";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String filePath = System.getProperty("user.dir") + File.separator + "uploadFiles" + File.separator;
		System.out.println(filePath);
		
		for (String file : fileNames) {
			System.out.println(file);
			fullFileName = fullFileName + filePath + file + "\n";
			System.out.println(fullFileName);
		}
		fullFileName = fullFileName.trim();
		System.out.println(fullFileName);
	}

}
