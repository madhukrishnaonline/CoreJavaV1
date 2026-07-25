package main;

import java.util.Scanner;

public class StringIndex 
{
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the String :: ");
       String str = sc.nextLine();
       int len = str.length();
       for(int i=0;i<=len-1;i++)
       {
    	   char ch = str.charAt(i);
    	   System.out.print(ch+" ");
       }
       System.out.println("\n===Reverse Order===");
       for(int i=len-1;i>=0;i--)
       {
    	   char ch2 = str.charAt(i);
    	   System.out.print(ch2+" ");
       }
       System.out.println("\nEnter the index Value to Display Character ::");
       int index = sc.nextInt();
       if(index>=0 && index<=len-1)
       {
    	   char ch3 = str.charAt(index);
    	   System.out.println("Char :: "+ch3);
       }
       else
       {
    	   System.out.println("Invalid Index Value.....");
       }
       sc.close();
	}
}