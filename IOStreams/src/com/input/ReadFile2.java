package com.input;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile2 {
	public static void main(String[] args) {
		
		try (FileReader reader = new FileReader("D:\\corejava\\Files\\varshith.txt");){
			
			int ch = 1;
			while((ch = reader.read()) != -1) {
				//System.out.print((ch);// This will print the askey value of the character
				System.out.print((char)ch);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
