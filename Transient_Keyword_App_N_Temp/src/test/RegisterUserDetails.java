package test;
import java.util.Scanner;
public class RegisterUserDetails extends UserDetails {
	public UserDetails register(Scanner sc)
	  {
		  UserDetails ud = new UserDetails();
		  System.out.println("Enter the User Name:");
		  super.uName = new String(sc.nextLine());
		  System.out.println("Enter the User Id:");
		  super.uId = new String(sc.nextLine());
		  System.out.println("Enter the Password:");
		  super.uPassword = new String(sc.nextLine());
		  System.out.println("Enter user eMailId:");
		  super.eMail = new String(sc.nextLine());
		  return ud;
	  }
}
