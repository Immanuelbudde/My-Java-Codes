package com.practice;

public class ComString 
{
	public static void combineString(String str1, String str2)
	{
		int len1=str1.length();
		int len2=str2.length();
		int maxlength=(len1>len2)?len1:len2;
		
		StringBuffer combString =new StringBuffer();
		for(int i=0;i<maxlength;i++)
		{
			if(i<str1.length())
				combString.append(str1.charAt(i));
			if(i<str2.length())
				combString.append(str2.charAt(i));	
		}
		System.out.println(combString);
	}


	


	public static void main(String[] args) 
	{
		combineString("Budde","Immanuel");
		


	}

}
