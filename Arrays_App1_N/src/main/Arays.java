package main;

import java.util.Scanner;

@SuppressWarnings("removal")
public class Arays
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array to hold data ::");
		int n = sc.nextInt();
		Integer size[] = new Integer[n];
		System.out.println("Enter the "+n+" integer objects to hold ::");
		for(int i=0;i<=n-1;i++)
		{
			size[i] = new Integer(sc.nextInt());
		}
		System.out.println("===Displaying using Old for loop===");
		for(int i=0;i<=n-1;i++)
		{
			System.out.println(size[i]);
		}
		System.out.println("===Display using java5(Tiger) for loop===");
		for(Integer in:size)
		{
			System.out.println(in.toString());
		}
		System.out.println("===String Objects===");
		String [] s = {"madhu","krishna","kummari"};
		for(String str:s)
		{
		   System.out.print(str+" ");
		}
	    sc.close();
	}

}
