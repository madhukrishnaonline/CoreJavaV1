package test;
public class DisplayUserDetails extends RegisterUserDetails {
	 public void display()
	  {
		  System.out.println("====User Details====");
		  System.out.println("UserName:"+super.uName);
		  System.out.println("User Id:"+super.uId);
		  System.out.println("User Password:"+super.uPassword);
		  System.out.println("User Email:"+super.eMail);
	  }
}
