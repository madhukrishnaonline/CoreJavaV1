package main2;

import java.util.Scanner;

public class FindCharacters {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
	       System.out.println("Enter the String:");
	       String str = sc.nextLine();
	        int len = str.length();
	        int vowel=0,consonents=0,numbers=0;
	        int sum=0;
	        for(int i=0;i<=len-1;i++)
	        {
	        	char ch = str.charAt(i);
	            switch(ch)
	            {
	            case 'a':vowel++;
	               break;
	            case 'e':vowel++;
	               break;
	            case 'i':vowel++;
	                break;
	            case 'o':vowel++;
	            	break;
	            case 'u':vowel++;
	            	break;
	            }//end of switch
	            int in = (int)ch;
	            if((in>=65 && in<=91) || (in>=97 && in<=122))
	            {
	            	consonents++;
	            }
	            if(in>=48 && in<=57)
	            {
	            	String st = String.valueOf(ch);
	            	int num = Integer.parseInt(st);
	            	numbers++;
	            	sum =sum+num;
	            }
	        }//end of loop
	        System.out.println("count of Vowels :: "+vowel);
	        System.out.println("Count of Consonents :: "+(consonents-vowel));
	        System.out.println("Count of numbers ::"+numbers);
	        System.out.println("Sum of Numbers ::"+sum);
	        System.out.println("Count of others :: "+(len-(vowel+consonents+numbers)));
	        sc.close();
	}
}
