package com.filehandling;

import java.io.File;
import java.io.IOException;

public class CreateNewFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String path="C:\\Users\\CSE-LAB3\\Desktop\\java\\Akshata.txt";
		File file=new File(path);
		try {
		file.createNewFile();

	}catch(IOException e) {
		e.printStackTrace();
	}

}
}
