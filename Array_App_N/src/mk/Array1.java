package mk;
import java.util.*;
public class Array1 
{
	@SuppressWarnings("removal")
	public static void main(String[] AA) 
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the size of an array:");
	int a = sc.nextInt();
	Integer a1[] = new Integer[a]; //array object
	System.out.println("Enter "+a+" Integer object:");
	for(int i=0;i<=a1.length-1;i++) 
	{
		a1[i]= new Integer(sc.nextInt()); 
		        //adding integer obj to array
	}//end of loop
	System.out.println("===Display Using Old for Loop===");
	for(int i=0;i<=a1.length-1;i++) 
	{
	    System.out.println(a1[i]);
	}
	System.out.println("===Display Using Extended for Loop===");
	for(Integer k:a1) 
	{
		 System.out.println(k);
	}
	sc.close();
	}
}
