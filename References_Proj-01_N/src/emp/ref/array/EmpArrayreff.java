package emp.ref.array;

import java.util.Scanner;

import test.Address;
import test.Contact;
import test.Display;
import test.EmployeeDetails;
import test.Register;

public class EmpArrayreff 
{

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the No.of Employee's :: ");
         int nof = Integer.parseInt(sc.nextLine());
         Register [] rg = new Register[nof];
         System.out.println("Enter "+nof+" Employee's Details ::");
         for(int i=0;i<rg.length;i++)
         {
        	 rg[i] = new Register();
        	 EmployeeDetails ed1= rg[i].register(sc);
        	 Display dis = new Display();
        	 dis.display(ed1);
         }
       for(Register r:rg)
       {
    	   System.out.println(r);
       }
         sc.close();
	}
}
