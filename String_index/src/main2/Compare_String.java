package main2;

import java.util.Scanner;

public class Compare_String {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
         System.out.println("Enter the String-1:");
         String str1 = sc.nextLine().strip();
         System.out.println("Enter the String-2:");
         String str2 = sc.nextLine().strip();
         System.out.println("===equals()===");
         if(str1.equalsIgnoreCase(str2))
         {
        	 System.out.println("Strings are equal....");
         }
         else
         {
        	 System.out.println("Strings are not equal...");
         }
         int s = str1.compareToIgnoreCase(str2);
         System.out.println("===compareTo()===");
         if(s==0)
         {
        	 System.out.println("Strings are equal...");
         }
         else
         {
        	 System.out.println("String are not Equal...");
         }
         sc.close();
	}
}
