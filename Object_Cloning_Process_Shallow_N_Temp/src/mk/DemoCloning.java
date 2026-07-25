package mk;
import test.*;
import java.util.*;
public class DemoCloning {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try(sc;)
		{
			try
			{
				EmployeeDetails empd = new EmployeeDetails();
				System.out.println("Enter the Employee Id:");
				empd.eId = sc.nextLine();
				System.out.println("Enter the Employee Name:");
				empd.eName = sc.nextLine();
				System.out.println("Enter the Employee Desg:");
				empd.desg = sc.nextLine();
				System.out.println("Enter the Employee Addr:");
				empd.addr = sc.nextLine();
				System.out.println("Enter the Emplouyee Mail:");
				empd.empc.mail = sc.nextLine();
				System.out.println("Enter the Employee PhoneNo:");
				empd.empc.phoneNo = sc.nextLong();
				System.out.println("****Employee Details****");
				System.out.println(empd.toString());
				System.out.println("HashCode of EmployeeContact: "+empd.empc.hashCode());
				System.out.println("HashCode of EmployeeDetails: "+empd.hashCode());
				
				System.out.println("****Duplicate Object****");
			    EmployeeDetails ob1 = (EmployeeDetails)empd.cloning();
			    System.out.println(ob1.toString());
			    System.out.println("HashCode of EmployeeContact: "+ob1.empc.hashCode());
			    System.out.println("HashCode of EmployeeDetails: "+ob1.hashCode());
			}//end of try
			catch(Exception ex)
			{
				ex.printStackTrace();
			}
		}//end of try-with-resource
	}
}
