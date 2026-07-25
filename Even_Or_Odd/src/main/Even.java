package main;

import java.util.Scanner;

public class Even 
{
      public int isEven(int x)
      {
    	  if(x%2==0)
    	  {
    		  return 1;
    	  }
    	  else
    	  {
    		  return 0;
    	  }
      }
      public static void main(String[] args)
      {
    	  Scanner sc = new Scanner(System.in);
    	  System.out.println("Enter the Number");
    	  int x = sc.nextInt();
    	  Even e = new Even();
    	  int i = e.isEven(x);
    	  System.out.println(i+" ");
    	  sc.close();
      }
}
