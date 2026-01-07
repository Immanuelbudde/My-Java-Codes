package com.input;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteFile {
	public static void main(String[] args) {
		
		try (FileOutputStream fos = new FileOutputStream("D:\\corejava\\Files\\kesava.txt"); DataOutputStream dos = new DataOutputStream(fos);){
			
			String data = "kesava is a bad boy....\n";
			data += "kesava always chitchat with saiteja and immu\n";
			data += "kesava always look at saiteja laptop\n";
			
			dos.writeBytes(data);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
