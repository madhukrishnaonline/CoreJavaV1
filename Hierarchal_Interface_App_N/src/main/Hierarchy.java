package main;

import java.util.Scanner;

import test.Greater;
import test.Smaller;

public class Hierarchy 
{

	public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number x ::");
        int x = sc.nextInt();
        System.out.println("Enter the number y ::");
        int y = sc.nextInt();
        System.out.println("====Choice====");
        System.out.println("1.Greater\n2.Smaller");
        System.out.println("Enter the Choice :: ");
        switch(sc.nextInt())
        {
        case 1:
        	 System.out.println(new Greater().compare(x, y));
        	break;
        case 2:
        	System.out.println(new Smaller().compare(x, y));
        	break;
        	default:
        		System.out.println("Invalid Choice....");
        }
        sc.close();
	}
}
