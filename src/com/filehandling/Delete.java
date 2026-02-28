package com.filehandling;

import java.io.File;

public class Delete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\Akshata.txt";
		File file=new File(path);
		System.out.println(file.delete());
		

	}

}
