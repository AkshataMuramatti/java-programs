package com.filehandling;

import java.io.File;

public class ReadWrite {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\data.txt";
		File file=new File(path);
		System.out.println(file.canRead());
		System.out.println(file.canWrite());

	}

}
