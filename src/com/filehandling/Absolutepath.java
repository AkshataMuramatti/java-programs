package com.filehandling;

import java.io.File;

public class Absolutepath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\data.txt";
		File file=new File(path);
		System.out.println(file.getAbsolutePath());

	}

}
