package main;

import java.util.Scanner;

import test.CConstructor;

public class Inherit2 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("User Id :: ");
		String uId = sc.nextLine();
		System.out.println("User Name :: ");
		String uName = sc.nextLine();
		System.out.println("Userb Password :: ");
		String uPswd = sc.nextLine(); 
       CConstructor cc = new CConstructor(uId,uName,uPswd);
       System.out.println(cc.toString());
       sc.close();
	}
}
