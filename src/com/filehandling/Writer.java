package com.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Writer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\Akshata.text";
		File file=new File(path);
		FileWriter writer;
		try {
			writer=new FileWriter(file);
			writer.write("hellow world");
			writer.flush();	
		}
		catch(IOException e) {
			e.printStackTrace();
			
		}


	}

}
