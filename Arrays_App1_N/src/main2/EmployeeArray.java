package main2;

import java.util.Scanner;

import com.aray.test.EmployeeDetails;

public class EmployeeArray
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array :: ");
        Integer size = Integer.parseInt(sc.nextLine());
        EmployeeDetails ed[] = new EmployeeDetails[size];
        System.out.println("Enter "+size+" Objects to hold :: ");
        for(int i=0;i<=size-1;i++)
        {
        	System.out.println("Enter Employee Id :: ");
        	String eId = sc.nextLine();
        	System.out.println("Enter Employee Name ::");
        	String eName = sc.nextLine();
        	System.out.println("Enter Employee Password ::");
        	String epswd = sc.nextLine();
        	System.out.println("Enter Employee's Phone No. ::");
        	Long phone = Long.parseLong(sc.nextLine());
        	ed[i] = new EmployeeDetails(eId, eName, epswd, phone);
        }
        System.out.println("===Employee's Details===");
        for(EmployeeDetails emd:ed)
        {
        	System.out.println(emd);
        	System.out.println(" ");
        }
        sc.close();
	}
}
