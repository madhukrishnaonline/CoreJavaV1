package main;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class SetInterface 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
    {
	     Scanner sc = new Scanner(System.in);
	     String name = null;
	     Set<Integer> st = null;
	    try(sc;)
	    {
	    	try
	    	{
	    		     while(true)
	    			 {
	    				 System.out.println("===Implementations of Set Interface===");
	    				 System.out.println("Select the Implementation :: ");
	    				 System.out.println("1.HashSet<E>\n2.LinkedHashSet<E>\n3.TreeSet<E>\n4.Exit");
	    	             switch(new Integer(sc.nextInt()))
	    	             {
	    	             case 1:
	    	            	 st = new HashSet<Integer>();
	    	            	 name = "HashSet<E>";
	    	                  break;
	    	             case 2:
	    	            	 st = new LinkedHashSet<Integer>();
	    	            	 name = "LinkedHashSet<E>";
	    	            	 break;
	    	             case 3:
	    	            	 st = new TreeSet<Integer>();
	    	            	 name = "TreeSet<E>";
	    	            	 break;
	    	             case 4:
	    	            	 System.out.println("Program Terminated....");
	    	            	 System.exit(0);
	    	            	 break;
	    	            	 default:
	    	            		 System.out.println("Invalid Selection.....");
	    	            		 break;
	    	             }//end of switch
	    	             System.out.println("****Operations on "+name+"****");
	    	             mk:
	    	            	while(true)
	    	            	{
	    	            		System.out.println("Select Choice :: ");
	    	               	 System.out.println("1.add\n2.remove\n3.CheckElement\n4.Descending\n5.exit");
	    	               	 switch(new Integer(sc.nextInt()))
	    	               	 {
	    	               	 case 1:
	    	               		 System.out.println("Enter The Element to be Add :: ");
	    	               		 Integer ele =new Integer(sc.nextInt());
	    	               		 st.add(ele);
	    	               		 System.out.println("Element Added :: "+ele);
	    	               		 System.out.println("The Total Elements :: "+st.toString());
	    	               		 break;
	    	               	 case 2:
	    	               		 if(st.isEmpty()) 
	    	               		 {
	    	               		     System.out.println("Set is Empty....");	 
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Elemen to be Remove :: ");
	    	               			 Integer rem = new Integer(sc.nextInt());
	    	               		if(st.remove(rem))
	    	               		{
	    	               			System.out.println("Element Removed...."+rem);
	    	               			System.out.println("Remaining Elements :: "+st.toString());
	    	               		}//end of if
	    	               		else
	    	               		{
	    	               			System.out.println("Element Not Found....");
	    	               		}//end of else
	    	               	     }//end of else
	    	               		 break;
	    	               	 case 3:
	    	               		 if(st.isEmpty())
	    	               		 {
	    	               			 System.out.println("Set is Empty....");
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Element To Retrive :: ");
	    	               			 Integer check = new Integer(sc.nextInt());
	    	               		if(st.contains(check))
	    	               		{
    	               			 System.out.println("Element Available :: "+check);
	    	               		}//end of if
	    	               		else
	    	               		{
	    	               			System.out.println("Element Not Found...."+check);
	    	               		}
	    	               		 }//end of else
	    	               		 break;
	    	               	 case 4:
	    	               		 Object []obj = st.toArray();
	    	               		 System.out.println("Descending Order");
	    	               		 for(int i=obj.length;i<=0;i--)
	    	               		 {
	    	               			 System.out.println(obj[i]);
	    	               		 }//end of for loop
	    	               		 break;
	    	               	 case 5:
	    	               		 System.out.println("Operations On "+name+"has been Stooped....");
	    	               		 break mk;
	    	               		 default:
	    	               			 System.out.println("Invalid Choioce....");
	    	               			 break mk;
	    	               	 }//end of switch
	    	            	}//end of loop
	    			 }//end of while
	    	}//end of try
	    	catch(InputMismatchException ime)
	    	{
	    		ime.printStackTrace();
	    	}
	    }//end of try-with-resource
	}//Main
}//OuterClass
