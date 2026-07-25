package test;

import java.util.Scanner;

public class Register {
   
	public EmployeeDetails register(Scanner sc)
   {
		Contact c = new Contact();
		Address ad = new Address(c);
		EmployeeDetails ed = new EmployeeDetails(ad);
	    System.out.println("Enter Employee's Id :: ");
	    ed.eId  = sc.nextLine();
	    System.out.println("Enter Employee's Name :: ");
	    ed.eName = sc.nextLine();
	    System.out.println("Enter Employee's Salary :: ");
	    ed.eSal = Float.parseFloat(sc.nextLine());
	    System.out.println("Enter Employee's Password :: ");
	    ed.epswrd = sc.nextLine();
	    System.out.println("Enter Employee's Address :: ");
	    ed.ad.addr = sc.nextLine();
	    System.out.println("Enter Employee's City :: ");
	    ed.ad.city = sc.nextLine();
	    System.out.println("Enter Employee's PinCode :: ");
	    ed.ad.pincode = Integer.parseInt(sc.nextLine());
	    System.out.println("Enter Employee's MailId :: ");
	    ed.ad.c.mailId = sc.nextLine();
	    System.out.println("Enter Employee's Phone No. :: ");
	    ed.ad.c.phone  = Long.parseLong(sc.nextLine());
	    return ed;
   }
}
