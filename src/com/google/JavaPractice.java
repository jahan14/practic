package com.google;

public class JavaPractice
{

	public static void main(String[] args)
	{
		String s="This is Java";
		
		int length = s.length();
		
		String reve="";
		
		for(int i=length-1;i>=0;i--)
		{
			char charAt = s.charAt(i);
			
			reve=reve+charAt;
		}
		
		System.out.println(reve);
	}	
}
