package com.filehandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ascii {

	public static void main(String[] args) {
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\Akshata.text";
		FileReader reader=null;
		try {
			reader=new FileReader(path);
			System.out.println((char)reader.read());
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e1) {
			e1.printStackTrace();
		}
		

	}

}
