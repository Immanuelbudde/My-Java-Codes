package com.practice;

public class RevWordWithOutChangePos 
{
	public static void printRevString(String input)
	{
		String words[]=input.split(" ");
		StringBuffer revString=new StringBuffer();
		for(int i=0;i< words.length;i++)
		{
			StringBuffer sb=new StringBuffer(words[i]);
			sb.reverse();
			revString.append(sb);
			if(i !=words.length)
				revString.append(" ");
		}
		System.out.println(revString.toString());
	}
	public static void main(String[]args)
	{
		printRevString("Immanuel");
		
		
	}

}
