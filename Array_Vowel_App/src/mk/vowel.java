package mk;
import java.util.*;
public class vowel 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
	   Scanner sc = new Scanner(System.in);
	   try(sc;){
		   try
		   {
			  System.out.println("Enter the size of array:");
			  Integer n = new Integer(Integer.parseInt(sc.nextLine()));
			  String [] s = new String[n];
			  System.out.println("Enter the "+n+" Objects to hold String");
			  for(int i=0;i<=s.length-1;i++)
			  {
				  s[i]=new String(sc.nextLine());				 
			  }//end of loop	
			  for(String str:s)
			  {
				  char ch = str.charAt(0);
					  switch(ch)
					  {
					  case 'a':
					  case 'A':
					  case 'e':
					  case 'E':
					  case 'i':
					  case 'I':
					  case 'o':
					  case 'O':
					  case 'u':
					  case 'U':
					  StringBuffer sb = new StringBuffer(str);
					  System.out.println("reverse of "+str+" is: "+sb.reverse());
					  break;
					default:
		   			System.out.println(str.toString());
					  }//end of switch
			  }//end of loop
			  System.out.println("===Displaying In Ascending Order===");
			    Arrays.sort(s);
			  for(String ar:s)
			  {
				  System.out.println(ar.toString());
			  }
		   }//end of try
		   catch(Exception ex)
		   {
			   System.out.println("Enter only Integer value...");
			   ex.getMessage();
		   }
	   }//end of try with
	}
}