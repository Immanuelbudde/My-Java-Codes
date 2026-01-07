package com.serial;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Serial {
	public static void main(String[] args) {
		
		try (FileInputStream fis = new FileInputStream("D:\\corejava\\Files\\atm.txt"); 
				ObjectInputStream ois = new ObjectInputStream(fis);){
			
			CreditCard card = (CreditCard)ois.readObject();
			System.out.println(card);
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
