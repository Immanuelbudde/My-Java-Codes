package com.input;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadFile {
	public static void main(String[] args) {
		
		try (FileInputStream fis = new FileInputStream("D:\\corejava\\Files\\varshith.txt"); DataInputStream dis = new DataInputStream(fis);){
			
			String line = "";
			while((line = dis.readLine()) != null) {
				System.out.println(line);
			}
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
