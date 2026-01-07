package com.practice;

public class PangramString 
{
	public static void checkPangram(String input)
	{
		input=input.toUpperCase();
		String str="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String alphabets[]=str.split("");
		boolean isPangram=true;
		for(String alphabet: alphabets)
		{
			if(input.contains(alphabet))
			continue;
			else
			{
				isPangram=false;
				break;
				
			}
		}
		if(isPangram)
		{
			System.out.println("PangramString");
		}
		else
		{
			System.out.println("not a pangramString");
		}
		
	}

	public static void main(String[] args) 
	{
		checkPangram("The quick brown fox jumps over the lazy dog");

	}

}
