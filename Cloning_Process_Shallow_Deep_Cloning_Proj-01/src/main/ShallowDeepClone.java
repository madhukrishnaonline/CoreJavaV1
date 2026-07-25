package main;

import java.util.Scanner;

import test.EmployeeDetails;

public class ShallowDeepClone
{

	public static void main(String[] args)
	{
        Scanner sc = new Scanner(System.in);
        EmployeeDetails emd = new EmployeeDetails();
        System.out.println("Enter Employee Name :: ");
        emd.name = sc.nextLine();
        System.out.println("Enter Employee Desg :: ");
        emd.desg= sc.nextLine();
        System.out.println("Enter Employee Email :: ");
        emd.empc.email = sc.nextLine();
        System.out.println("Enter Employee Phone :: ");
        emd.empc.phone = Long.parseLong(sc.nextLine());
        System.out.println("Enter Employee City :: ");
        emd.city = sc.nextLine();
        System.out.println("Enter Employee PinCode :: ");
        emd.pin = sc.nextInt();
        System.out.println("=====Employee Details=====");
        System.out.println("=====Original Objects=====");
        System.out.println(emd.toString());
        System.out.println(emd.empc.toString());
        System.out.println("HashCode of OuterObject :: "+emd.hashCode());
        System.out.println("HashCode of ReferredObject :: "+emd.empc.hashCode());
        System.out.println("=====Duplicate(BackUp) Objects=====");
        EmployeeDetails ob1 = (EmployeeDetails)emd.startCloning();
        System.out.println(ob1.toString());
        System.out.println(ob1.empc.toString());
        System.out.println("HashCode of OuterObject :: "+ob1.hashCode());
        System.out.println("HashCode of ReferredObject :: "+emd.empc.hashCode());
        sc.close();
	}
}
