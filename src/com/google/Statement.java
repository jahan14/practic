package com.google;

public class Statement
{

	public static void main(String[] args)
	{
	
		String s="abcdhkfAJAHJHBDJB%@#$!&%*^#*1324654757";
		
		int uppercase=0;
		
		int lowercase=0;
		
		int number=0;
		
		int splChar=0;
		
		for(int i=0;i<s.length();i++)
		{
			char charAt = s.charAt(i);
			
			if(charAt>='A' && charAt<='Z')
			{
				uppercase=uppercase+1;
			}
			else if(charAt>='a' && charAt<='z')
			{
				lowercase=lowercase+1;
			}
			else if(charAt>='0' && charAt<='9')
			{
				number=number+1;
			}
			else
			{
				splChar=splChar+1;
			}
		}
		
		System.out.println(uppercase);
		
		System.out.println(lowercase);
		
		System.out.println(number);
		
		System.out.println(splChar);
	}
}
