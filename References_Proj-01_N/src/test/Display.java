package test;

public class Display 
{
   public void display(EmployeeDetails ed)
   {
	   System.out.println("=====Employee Details====");
	   System.out.println("Employee's Id :: "+ed.eId);
	   System.out.println("Employee's Name :: "+ed.eName);
	   System.out.println("Employee's Password :: "+ed.epswrd);
	   System.out.println("Employee's Salary :: "+ed.eSal);
	   System.out.println("Employee's Address :: "+ed.ad.addr);
	   System.out.println("Employee's City :: "+ed.ad.city);
	   System.out.println("Employee's PinCode :: "+ed.ad.pincode);
	   System.out.println("Employee's MailId :: "+ed.ad.c.mailId);
	   System.out.println("Employee's PhoneNo. :: "+ed.ad.c.phone);
   }
}
