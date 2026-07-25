package sub;

import java.util.Scanner;

public class RegisterEmpDetails {
    public EmployeeDetails register(Scanner sc)
    {
    	EmployeeDetails ed = new EmployeeDetails();
         System.out.println("Enter Employee Id ::");
         ed.eId = sc.nextLine();
         System.out.println("Enter Employee Address ::");
         ed.eAddr = sc.nextLine();
         System.out.println("Enter Employee City ::");
         ed.eCity = sc.nextLine();
         System.out.println("Enter Employee Phone No ::");
         ed.phone = sc.nextLong();
         return ed;
    }
}
