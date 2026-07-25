package main;

import java.util.Scanner;

@SuppressWarnings("removal")
public class JaggedArray 
{
	public static void main(String[] args) 
	{
		  Scanner sc = new Scanner(System.in);
          System.out.println("Enter the size of an Array-1 ::");
	      int size1 = sc.nextInt();
	      Integer [] i1 = new Integer[size1];
	      System.out.println("Enter "+size1+" Objects to display ::");
	      for(int k=0;k<i1.length;k++)
	      {
	    	  i1[k] = new Integer(sc.nextInt());
	      }
	      System.out.println("Enter the size of an Array-2 ::");
	      int size2 = sc.nextInt();
	      Integer [] i2 = new Integer[size2];
	      System.out.println("Enter "+size2+" Objects to display ::");
	      for(int k=0;k<i2.length;k++)
	      {
	    	  i2[k] = new Integer(sc.nextInt());
	      }
	      Integer a[] [] = {i1,i2};
	      for(Integer [] p:a)
	      {
	    	  System.out.print("Array :: ");
	    	  for(Integer f:p)
	    	  {
	    		  System.out.print(f.toString()+" ");
	    	  }//inner loop
	    	  System.out.println();
	      }//outer loop
          sc.close();
	}
}
