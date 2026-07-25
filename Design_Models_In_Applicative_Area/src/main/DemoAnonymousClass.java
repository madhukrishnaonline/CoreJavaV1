package main;

import java.util.Scanner;

import test.Access;
import test.IComparable;

public class DemoAnonymousClass
{
	public static void main(String[] args)
    {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter Number X :: ");
         int x = sc.nextInt();
         System.out.println("Enter Number Y :: ");
         int y = sc.nextInt();
         IComparable ic = Access.getAccess();
         ic.compare(x, y);
         sc.close();
	}
}