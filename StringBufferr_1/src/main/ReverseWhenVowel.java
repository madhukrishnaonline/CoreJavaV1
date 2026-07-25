package main;

import java.util.Scanner;

public class ReverseWhenVowel {

	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the String :: ");
       String str = sc.nextLine();
       int len = str.length();
       int vowel =0;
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
       }//end of loop
       StringBuffer sb = new StringBuffer(str);
       sb.append(vowel);
       if(str.contains(sb))
       {
    	   System.out.println(sb.reverse());
       }
       sc.close();
	}

}
