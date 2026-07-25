package main;

import java.util.Scanner;

import sub.*;

public class EmployeeMain {
 
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RegisterEmpDetails red = new RegisterEmpDetails();
        EmployeeDetails ed = red.register(sc);
        DisplayEmpDetails ded = new DisplayEmpDetails();
        ded.displayDetails(ed);
        sc.close();
	}

}
