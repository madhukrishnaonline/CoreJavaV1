package main;

import java.util.Scanner;

public class Palindrome
{
	 public void palindrome(String str)
     {
		 StringBuffer sb = new StringBuffer(str);
		 sb.reverse();
		 String rev = sb.toString();
		 if(rev.equals(str))
		 {
			 System.out.println("Palindrome...");
		 }
		 else
		 {
			 System.out.println("Not a Palindrome....");
		 }
     }
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
  	   System.out.println("Enter the String :: ");
  	   String str = sc.nextLine();
  	   Palindrome pd = new Palindrome();
  	   pd.palindrome(str);
       sc.close();
	}
}
