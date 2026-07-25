package mk;

import java.util.Scanner;

import test.EmployeeContact;

public class EmployeeDetails {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee City:");
		String city = sc.nextLine();
		System.out.println("Enter Employee Address:");
		String addr = sc.nextLine();
		System.out.println("Enter Employee Cell:");
		String cell = sc.nextLine();
		EmployeeContact ec = new EmployeeContact(city,addr,cell);
		System.out.println("====Employee Details====");
		String str = ec.toString();
		System.out.println(str);
	}
}
