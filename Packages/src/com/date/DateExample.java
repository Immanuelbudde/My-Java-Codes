package com.date;
import java.util.Date;
public class DateExample {
	public static void main(String[] args) {
		Date obj = new Date();
		
		System.out.println(obj);
		
		System.out.println(obj.getDate());
		System.out.println(obj.getDay());
		System.out.println(obj.getHours());
		System.out.println(obj.getMinutes());
		System.out.println(obj.getSeconds());
		System.out.println(obj.getTime());
		System.out.println(obj.getYear());//it will print year after the 1990 .. it will count form 1990
		
		Date obj1 = new Date("10/03/1996");
		Date obj2 = new Date("10/03/1999");
		Date obj3 = new Date("10/03/2000");
		
		System.out.println(obj3.after(obj2));
		System.out.println(obj1.before(obj2));
	}

}
