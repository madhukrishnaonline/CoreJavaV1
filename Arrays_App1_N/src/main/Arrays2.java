package main;

import java.util.Arrays;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Arrays2 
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
    	    StringBuffer sb = new StringBuffer(ob.nextToken());
    	    System.out.print(sb.reverse()+" ");
    	 }//end of while loop
    	 System.out.println();
     }//end of for loop
     Arrays.sort(str);
     System.out.println("\n===after sort===");
     for(String k:str)
     {
      System.out.println(k);
	  }
      sc.close();
	}
}
