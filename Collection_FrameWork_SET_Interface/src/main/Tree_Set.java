package main;

import java.util.TreeSet;

public class Tree_Set
{
	public static void main(String[] args) 
	{
         TreeSet<String> ts = new TreeSet<String>();
         ts.add(new String("Madhu"));
         ts.add(new String("krishna"));
         ts.add(new String("Kummari"));
         System.out.println(ts.toString());
         System.out.println("Descending Order :: "+ts.descendingSet());
         System.out.println(ts.first());
         
	}
}
