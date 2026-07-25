package main;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Arrays3 
{
	public static void main(String[] args) 
	{
	 Scanner sc = new Scanner(System.in);
     System.out.println("Enter the size of an array :: ");
     Integer size = Integer.parseInt(sc.nextLine());
     String str[] = new String[size];
     System.out.println("Enter "+size+" String Objects :: ");
     for(int i=0;i<=size-1;i++)
     {
    	 str[i] = new String(sc.nextLine());
     }
     for(String s:str)
     {
       System.out.println(s);
	 }
     System.out.println("===reverse Operation===");
     System.out.println("Enter the Delimeter ::");
	 String dm = sc.nextLine();
     for(String st:str)
     {
    	 StringTokenizer ob = new StringTokenizer(st,dm);
    	 while(ob.hasMoreTokens())
    	 {
    		 String stg = ob.nextToken();
    		 switch(stg.charAt(0))
    		 {
    		 case 'a':
    		 case 'A':
    		 case 'e':
    		 case 'E':
    		 case 'i':
    		 case 'I':
    		 case 'o':
    		 case 'O':
    		 case 'u':
    		 case 'U':
    			    StringBuffer sb = new StringBuffer(stg);
    	    	    System.out.print(sb.reverse()+" ");
    			 break;
    			 default:
    				 System.out.print(stg+" ");
    		 }//end of switch
    	 }//end of while loop
    	 System.out.println();
     }//end of for loop
      sc.close();
	}
}
