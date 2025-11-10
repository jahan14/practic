package com.google;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class Hashmappractice 
{

	public static void main(String[] args)
	{
		
		HashMap<Integer, String> hm=new HashMap<>();
		
		hm.put(1, "Saleem");
		
		hm.put(2, "Jahan");
		
		hm.put(3, "Fathima");
		
		hm.put(4, "Syed");
		
		hm.put(5, "Ali");
		
		System.out.println(hm);
		
		System.out.println(hm.get(3));
		
		Set<Entry<Integer,String>> entrySet = hm.entrySet();
		
		for(Entry<Integer,String> x:entrySet)
		{
			System.out.println(x);
		}
		
		Set<Integer> s=hm.keySet();
		
		System.out.println(s);
		
		Collection<String> c=hm.values();
		
		System.out.println(c);
		
	}
}
