package com.serial;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class DeSerial {
	public static void main(String[] args) {
		
		try (FileOutputStream fos = new FileOutputStream("D:\\corejava\\Files\\atm.txt"); 
				ObjectOutputStream dos = new ObjectOutputStream(fos);){
			
			CreditCard card = new CreditCard("4521 4215 6325", "Gundu Deepika", 917, 1433);
			dos.writeObject(card);
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
