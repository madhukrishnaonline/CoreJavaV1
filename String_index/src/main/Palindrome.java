package main;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        int len = str.length();
        int k = len-1;
        int count=0;
        for(int i=0;i<=len-1;i++)
        {
        	char ch1 = str.charAt(i);
        	char ch2 = str.charAt(k);
        	if(ch1==ch2)
        	{
        		count++;
        	}
        	k--;
        }//end of loop
        if(count==len)
        {
        	System.out.println("Palindrome String...");
        }
        else
        {
        	System.out.println("Not a Palindrome String...");
        }
        
        sc.close();
	}
}
