package test;

import java.util.Scanner;

import mk.Greater;
import mk.Smaller;

public class GetGreatSmall {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number x:");
		int x = sc.nextInt();
		System.out.println("Enter The Number y:");
		int y = sc.nextInt();
		System.out.println("Enter The Number z:");
		int z = sc.nextInt();
		System.out.println("===Choice===");
		System.out.println("Enter the Choice");
		System.out.println("1.Greater\n2.Smaller");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			Greater gt = new Greater();
			int res = gt.compare(x, y, z);
			System.out.println("Greater Number: " + res);
			break;
		case 2:
			Smaller sm = new Smaller();
			int res1 = sm.compare(x, y, z);
			System.out.println("SmallerNumber: " + res1);
			break;
			default:
				System.out.println("Invalid Choice...");
		}
		sc.close();
	}
}
