package main;

import java.util.Scanner;

import test.ICompare;

public class IComparable
{
	public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter number 1 :: ");
       int x = sc.nextInt();
       System.out.println("Enter number 2 :: ");
       int y = sc.nextInt();
       System.out.println("Enter number 3 :: ");
       int z = sc.nextInt();
       System.out.println("Choice");
       System.out.println("1.Greater\n2.Smaller");
       System.out.println("Enter the Choice :: ");
       switch(sc.nextInt())
       {
       case 1:
    	   ICompare ic = new ICompare()
    	   {
    		   @Override
    		  public int compare(int x,int y,int z)
    		  {
    			  if(x>y && x>z)
    			  {
    				  System.out.println("Greater Value x :: "+x);
    				  return x;
    			  }
    			  else if(y>x && y>z)
    			  {
    				  System.out.println("Greater Value y :: "+y);
    				  return y;
    			  }
    			  else
    			  {
    				  System.out.println("Greater Value z :: "+z);
    				  return z;
    			  }
    		  }
    	   };
    	   ic.compare(x, y, z);
    	   break;
       case 2:
    	   ICompare ic1 = new ICompare()
    	   {
    		   @Override
    		  public int compare(int x,int y,int z)
    		  {
    			  if(x<y && x<z)
    			  {
    				  System.out.println("Smaller Value x :: "+x);
    				  return x;
    			  }
    			  else if(y<x && y<z)
    			  {
    				  System.out.println("Smaller Value y :: "+y);
    				  return y;
    			  }
    			  else
    			  {
    				  System.out.println("Smaller Value z :: "+z);
    				  return z;
    			  }
    		  }
    	   };
    	   ic1.compare(x, y, z);
    	   break;
    	   default:
    		   System.out.println("Invalid Choice....");
       }
       sc.close();
	}
}