package com.input;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile2 {
	public static void main(String[] args) {
		
		try (FileWriter writer = new FileWriter("D:\\corejava\\Files\\vimala.txt");){
			
			String data = "Vimala is a bad boy....\n";
			data += "Vimala always eats something in class\n";
			data += "Vimala laptop always troubled\n";
			
			writer.write(data);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
