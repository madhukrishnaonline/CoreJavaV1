package main;

import java.util.Scanner;

import test.Display;
import test.EmployeeDetails;
import test.Register;

public class EmployeeReference 
{

	public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        Register rg = new Register();
        EmployeeDetails ed = rg.register(sc);
        Display dis = new Display();
        dis.display(ed);
        sc.close();
	}
}
