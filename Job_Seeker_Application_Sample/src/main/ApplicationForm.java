package main;

import java.util.Scanner;

public class ApplicationForm 
{
   public boolean validateUserName(String userName)
   {
	   Scanner sc = new Scanner(System.in);
	   try(sc;)
	   {
		   try
		   {
			   System.out.println("Enter UserName");
			   String uName = sc.nextLine();
			   int len = uName.length();
			   if(len>=8 && len<=20)
			   {
				   if(uName.endsWith("_job"))
				   {
					   System.out.println("You Successfully Registered......");
					   return true;
				   }
				   else
				   {
					   System.out.println("username should ends with  _job");
					   return false;
				   }
			   }
			   else
			   {
				   System.out.println("UserName Must contain atleast 8 Characters....");
				   return false;
			   }
		   }
		   catch(Exception e)
		   {
			   e.printStackTrace();
		   }
	   }//resource
	return false;
   }//method
	public static void main(String[] args) 
	{
        ApplicationForm af = new ApplicationForm();
        String userName = null;
		boolean bl = af.validateUserName(userName);
		System.out.println(bl);
	}//main
}//class
