package com.input;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

public class PrintWriterExample {
	public static void main(String[] args) {
		
		try (PrintWriter writer = new PrintWriter("D:\\corejava\\Files\\junnu.txt");){
			
			String data = "Junnu Varshit is a Scientist";
			data += "Varshith from Bihar\n";
			data += "Varshith IQ 226\n";
			data += "Varshith is a Topper in ethical hacking\n";
			data += "Varshith Completed FRCS\n";
			
			writer.write(data);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
