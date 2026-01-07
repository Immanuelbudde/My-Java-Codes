package com.input;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
public class ScannerRead {
	public static void main(String[] args) {
		try (FileInputStream fis=new FileInputStream("D:\\corejava\\Files\\varshit.txt");
					Scanner obj=new Scanner(fis);){
					while(obj.hasNextLine()){
						System.out.println(obj.nextLine());
					}
				}
				catch (FileNotFoundException e) {
					e.printStackTrace();
				}
				catch (IOException e) {
					e.printStackTrace();
				}

		}

	}


