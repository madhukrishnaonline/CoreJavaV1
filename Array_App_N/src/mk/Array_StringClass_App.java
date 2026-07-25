package mk;
import java.util.*;
public class Array_StringClass_App 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		try(sc;)
		{
			try
			{
		  System.out.println("Enter the size of an Array:");
		  Integer size = new Integer(Integer.parseInt(sc.nextLine()));
		  String s[] = new String[size]; //creating Array Object
		  System.out.println("Enter the "+size+" objects to hold:");
		  for(int i=0;i<=s.length-1;i++)
		  {
			  s[i]=new String(sc.nextLine());
			  //adding string object to array
		  }//end of loop
		  System.out.println("===Displaying Objects Using Old for Loop===");
		  for(int i=0;i<=s.length-1;i++)
		  {
			  System.out.println(s[i].toString());
		  }
		  System.out.println("===Displaying Objects Using Extended for Loop(java5)==="); 
		   for(String f:s)
		   {
			   System.out.println(f.toString());
		   }//end of loop
		     Spliterator<String> sp = Arrays.spliterator(s);
		     System.out.println("===Displaying Objects Using SplIterator(Java8)===");
		     sp.forEachRemaining((ob)->
		     {
		    	 System.out.println(ob.toString());
		     });
		     System.out.println("===Displaying Objects After Sorting===");
		     Arrays.sort(s);
		     for(String a:s)
		     {
		    	 System.out.println(a.toString());
		     }
		     System.out.println("===Displaying Objects In Descending Order===");
		     for(int i=s.length-1;i>=0;--i)
		     {
		    	 System.out.println(s[i].toString());
		     }
			}//end of try
			catch(Exception e)
			{
				System.out.println("Enter only integer value...");
				e.getMessage();
			}
		}//end of try-with-resource
	}
}
