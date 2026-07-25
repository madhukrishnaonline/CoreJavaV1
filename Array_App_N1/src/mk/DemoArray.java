package mk;
import java.util.*;
public class DemoArray 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
	  Scanner sc = new Scanner(System.in);
	  try(sc;)
	  {
		  try
		  {
		  System.out.println("Enter the he size of an array :");
		  int n = new Integer(sc.nextInt());
		  String s[] = new String[n];
		  System.out.println("Enter the "+n+" objects to hold String Objects:");
		   for(int i=0;i<=n-1;i++) 
		   {
			// int s[i]= Integer.parseInt(sc.nextLine());
		   }//end of loop	
		   System.out.println("===Display Using Old for loop===");
		   for(int i=0;i<=s.length-1;++i) 
		   {
		   System.out.println(s[i].toString());
		   }//end of old for
		  }//end of try
		  catch(Exception e)
		  {
			  e.printStackTrace();
		  }
	  }//end of try-with-resource
	}
}
