package main;

import java.util.Scanner;

public class CharactersBuffer {

	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the String ::");
       String str = sc.nextLine();
       int len = str.length();
       int vowel=0,alphabets=0,numbers=0;
       for(int i=0;i<=len-1;i++)
       {
    	   char ch = str.charAt(i);
    	   switch(ch)
    	   {
    	   case 'a': vowel++;
    	       break;
    	   case 'e': vowel++;
    	       break;
    	   case 'i': vowel++;
    	       break;
    	   case 'o': vowel++;
    	       break;
    	   case 'u': vowel++;
    	       break;
           }//end of switch
    	   int p = (int)ch;
    	   if((p>=65 && p<=91) || (p>=97 && p<=122))
    	   {
    		   alphabets++;
    	   }
    	   if(p>=48 && p<=57)
    	   {
    		   numbers++;
    	   }
       }//end of loop
       StringBuffer sb1 = new StringBuffer();
       sb1.append(vowel);
       System.out.println("count of vowels :: "+sb1.toString());
       StringBuffer sb2 = new StringBuffer();
       sb2.append(alphabets-vowel);
       System.out.println("count of consonents :: "+sb2.toString());
       StringBuffer sb3 = new StringBuffer();
       sb3.append(numbers);
       System.out.println("count of numbers :: "+sb3.toString());
       StringBuffer sb4 = new StringBuffer();
       sb4.append(len-(alphabets+numbers));
       System.out.println("count of others :: "+sb4.toString());
       sc.close();
	}
}
