package main2;

import java.util.Scanner;

public class Greatest 
{
         public int getGreatest(int x,int y)
         {
        	 if(x<0 || y<0)
        	 {
        		 System.out.println("Result :: ");
        		 return -1;
        	 }
        	 else if(x==0 || y==0)
        	 {
        		 System.out.println("Result :: ");
        		 return -2;
        	 }
        	 else
        	 {
        		 if(x>y)
        		 {
        			 System.out.println("Greatest Number :: ");
        			 return x;
        		 }
        		 else
        		 {
        			 System.out.println("Greatest Number :: ");
        			 return y;
        		 }
        	 }
         }
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
          System.out.println("Enter the Number x:");
          int x = sc.nextInt();
          System.out.println("Enter the number y:");
          int y = sc.nextInt();
          Greatest g = new Greatest();
          int i = g.getGreatest(x, y);
          System.out.println("  "+i);
        sc.close();
	}
}
