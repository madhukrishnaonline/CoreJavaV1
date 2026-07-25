package main2;

import java.util.Scanner;

public class FindVowel 
{
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the String:");
       String str = sc.nextLine();
        int len = str.length();
        int count=0;
        for(int i=0;i<=len-1;i++)
        {
        	char ch = str.charAt(i);
            switch(ch)
            {
            case 'a':count++;
            case 'A':count++;
              System.out.println("vowel :: "+ch);
               break;
            case 'e':count++;
            case 'E':count++;
            System.out.println("vowel :: "+ch);
               break;
            case 'i':count++;
            case 'I':count++;
            System.out.println("vowel :: "+ch);
                break;
            case 'o':count++;
            case 'O':count++;
            System.out.println("vowel :: "+ch);
            	break;
            case 'u':count++;
            case 'U':count++;
            System.out.println("vowel :: "+ch);
            	break;
            }//end of switch
        }//end of loop
        System.out.println("count of Vowels :: "+count);
        System.out.println("ASCII Values for "+str);
        for(int n=0;n<=len-1;n++)
        {
        	int code = str.codePointAt(n);
        	System.out.print(code+" ");
        }
        System.out.println("\nEnter the index Value to display char's ASCII :");
        int index = sc.nextInt();
       if(index>=0 && index<=len-1)
       {
    	   char chr = str.charAt(index);
    	   System.out.println(chr);
       }//end of if
       else
       {
    	   System.out.println("Invalid Index Value...");
       }
       sc.close();
	}
}
