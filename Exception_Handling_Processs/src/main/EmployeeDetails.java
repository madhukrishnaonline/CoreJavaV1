package main;

import java.util.InputMismatchException;
import java.util.Scanner;

import test.Designation;

@SuppressWarnings("serial")
public class EmployeeDetails extends Exception
{
	public EmployeeDetails(String msg)
	{
		super(msg);
	}
	public static void main(String[] args)
	{
         Scanner sc = new Scanner(System.in);
         try
         {
        	 System.out.println("Enter Employee Id :: ");
        	 String eId = sc.nextLine();
        	 int len = eId.length();
        	 if(!(len==6))
        	 {
        		 EmployeeDetails ed =  new EmployeeDetails("Invalid Id...");
        		 throw ed;
        	 }
        	 System.out.println("Enter Employee Name :: ");
        	 String eName = sc.nextLine();
        	 System.out.println("Enter Employee's Designation :: ");
        	 String desg = sc.nextLine();
        	 Designation dg = new Designation();
        	 boolean bl = dg.verify(desg);
        	 if(!bl)
        	 {
        		 EmployeeDetails ed =  new EmployeeDetails("Invalid Designation...");
        		 throw ed;
        	 }
        	 System.out.println("Enter Employee's Salary :: ");
        	 float sal = sc.nextFloat();
        	 if(sal<=15000)
        	 {
        		 EmployeeDetails ed =  new EmployeeDetails("Invalid Minimum Salary...");
        		 throw ed;
        	 }
        	 System.out.println("*****Employee Details*****");
        	 System.out.println("Employee's Id :: "+eId);
        	 System.out.println("Employee's Name :: "+eName);
        	 System.out.println("Employee's Designation :: "+desg);
        	 System.out.println("Employee's Salary :: "+sal);
        	 float salary = (float)sal*12;
        	 System.out.println("Employee's CTC :: "+salary);
         }
         catch(InputMismatchException ime)
         {
        	 System.out.println("Enter Integer Values only...");
         }
         catch(EmployeeDetails ed)
         {
        	 System.out.println(ed.getMessage());
         }
         finally
         {
         sc.close();
         }//end of finally
	}
}
