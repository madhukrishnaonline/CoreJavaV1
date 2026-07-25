package mk;
import java.util.*;
import test.*;
public class DemoException {
	@SuppressWarnings("removal")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try(sc;)
		{
			try
			{
				System.out.println("Enter the HostelName: ");
				String hName = new String(sc.nextLine());
				System.out.println("Enter the HostelType: ");
				String hType  = new String(sc.nextLine());
				/**System.out.println("Enter the Address: ");
				String addr = new String(sc.nextLine());*/
				System.out.println("Enter the Hostel Fee: ");
				Integer hFee = new Integer(sc.nextInt());
				if(hFee<=6000)
				{
				HostelDetails hd = new HostelDetails(hName,hType,"Ameerpet",hFee);
				System.out.println("====Hostel Details====");
				System.out.println(hd+" ");
				}//end of if
				else
				{
					System.out.println("Invalid Hostel Fee....");
				}
			}//end of try
			catch(InputMismatchException ime)
			{
			    System.out.println("Enter the Integer Data Only....");
				ime.printStackTrace();
			}
		}//end of try-with-resource
	}
}