package com.date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
public class DateFormatExample {
	public static void main(String[] args) {
		
		Date obj = new Date();
		
		DateFormat format1 = new SimpleDateFormat("dd/MM HH:mm");
		String format = format1.format(obj);
		System.out.println(format);
		
		DateFormat format2 = new SimpleDateFormat("yyyy/dd/MM HH:mm:ss");
		format = format2.format(obj);
		System.out.println(format);
		
		DateFormat format3 = new SimpleDateFormat("dd/MMM/yyyy");
		format = format3.format(obj);
		System.out.println(format);
		
		DateFormat format4 = new SimpleDateFormat("dd/MMMM/yyyy");
		format = format4.format(obj);
		System.out.println(format);
		
		DateFormat format5 = new SimpleDateFormat("EE/MMMM/yyyy");
		format = format5.format(obj);
		System.out.println(format);
		
		DateFormat format6 = new SimpleDateFormat("EEEE/MMMM/yyyy");
		format = format6.format(obj);
		System.out.println(format);
	}

}
