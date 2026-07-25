package mk;
import java.util.*;
import test.*;
@SuppressWarnings("serial")
public class Exception2 extends Exception
{
	public Exception2(String msg) 
	{
		super(msg);
	}
	public static void main(String[] args) throws Exception2 
	{
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter Emp Id:");
			String id = sc.nextLine();
			if(!(id.length()==4)) 
			 {
				Exception2 ex = new Exception2("Invalid Id...");
				throw ex;
			 }//end of if
			System.out.println("Enter Emp Designation:");
			String desg = sc.nextLine().toUpperCase();
			Designation dg = new Designation();
			boolean dsg = dg.verify(desg);
			if(!dsg) {
				Exception2 ex = new Exception2("Invalid Designation..");
				throw ex;
			}//end of if
			System.out.println("Enter Employee Name:");
			String name = sc.nextLine();
			System.out.println("Enter Emp Basic Salary:");
			int bsal = sc.nextInt();
			if(bsal<12000) {
				Exception2 ex = new Exception2("Invalid bsal...");
				throw ex;
			}//end of if
			float totSal = bsal+(12*bsal);
			System.out.println("Emp Details...");
			System.out.println("Emp Name:"+name);
			System.out.println("Emp Id:"+id);
			System.out.println("Emp Designation:"+desg);
			System.out.println("Emop Total Sal:"+totSal);
		   }//end of try block
		catch(Exception2 ex) 
		 {
			System.out.println(ex.getMessage());
		 }//end of catch block
		catch(InputMismatchException ime) {
			System.out.println("Enter Only Integer Values...");
		}
		finally 
		{
			sc.close();
		}
	}
}
