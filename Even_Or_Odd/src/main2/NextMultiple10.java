package main2;

import java.util.Scanner;

public class NextMultiple10 
{
   public int nextMultiple(int x)
   {
	   if(x<0)
	   {
		   return -1;
	   }
	   else if(x==0)
	   {
		   return-2;
	   }
	   else
	   {
		   if(x%2==1)
		   {
			   System.out.println("The Next Multiple of "+x);
			   int v = x/10;
			   return  (v+1)*10;
		   }
		   else 
		   {
			   System.out.println("Even Number:");
			   return x;
		   }
	   }
   }
	public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  System.out.println("Enter the Number:");
	  int x = sc.nextInt();
	  NextMultiple10 nm = new NextMultiple10();
	  int in = nm.nextMultiple(x);
	  System.out.println(in);
	  sc.close();
	}
}
