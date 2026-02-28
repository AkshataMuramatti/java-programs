package com.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class TreeWordWriter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\Akshata.text";
		File file=new File(path);
		Scanner sc=new Scanner(System.in);
		FileWriter writer;
		try {
			String s1=sc.next();
			String s2=sc.next();
			String s3=sc.next();
			writer=new FileWriter(file,true);
			writer.write(s1);
			writer.write(s2);
			writer.write(s3);
			writer.flush();
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		finally {
			sc.close();
	
		
		}
				

	}

}
