package main;

import java.util.Scanner;

public class Palindrom{
	  public static void isPalindrome(String str)
      {
    	  StringBuffer sb = new StringBuffer(str);
    	  sb.reverse();
    	  String rev = sb.toString();
    	  if(str.equals(rev))
    	  {
    		  System.out.println("Palindrome String...");
    	      //return true;
    	  }
    	  else
    	  {
    		  System.out.println("Not a Palindrome String....");
    	   //  return false;
    	  }
      }
	public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter the String:");
          String str = sc.nextLine();
          Palindrom.isPalindrome(str);
          sc.close();
	}

}
