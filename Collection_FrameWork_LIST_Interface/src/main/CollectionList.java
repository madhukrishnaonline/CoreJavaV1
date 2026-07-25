package main;

import java.util.List;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.Vector;

public class CollectionList
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
    {
	     Scanner sc = new Scanner(System.in);
	     String name = null;
	     List<Integer> lt = null;
	    try(sc;)
	    {
	    	try
	    	{
	    		     while(true)
	    			 {
	    				 System.out.println("===Implementations of Set Interface===");
	    				 System.out.println("Select the Implementation :: ");
	    				 System.out.println("1.ArrayList<E>\n2.LinkedList<E>\n3.Vector<E>\n4.Exit");
	    	             switch(sc.nextInt())
	    	             {
	    	             case 1:
	    	            	 lt = new ArrayList<Integer>();
	    	            	 name = "ArrayList<E>";
	    	                  break;
	    	             case 2:
	    	            	 lt = new LinkedList<Integer>();
	    	            	 name = "LinkedList<E>";
	    	            	 break;
	    	             case 3:
	    	            	 lt = new Vector<Integer>();
	    	            	 name = "Vector<E>";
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
	    	               	 System.out.println("1.add\n2.remove\n3.CheckElement\n4.add(index,e)\n5.remove(index)\n6.get(index)\n7.set(index,e)\n8.exit");
	    	               	 switch(sc.nextInt())
	    	               	 {
	    	               	 case 1:
	    	               		 System.out.println("Enter The Element to be Add :: ");
	    	               		 int ele = sc.nextInt();
	    	               		 lt.add(ele);
	    	               		 System.out.println("Element Added :: "+ele);
	    	               		 System.out.println("The Total Elements :: "+lt.toString());
	    	               		 break;
	    	               	 case 2:
	    	               		 if(lt.isEmpty()) 
	    	               		 {
	    	               		     System.out.println("Set is Empty....");	 
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Elemen to be Remove :: ");
	    	               			 Integer rem =new Integer(sc.nextInt());
	    	               		if(lt.remove(rem))
	    	               		{
	    	               			System.out.println("Element Removed...."+rem);
	    	               			System.out.println("Remaining Elements :: "+lt.toString());
	    	               		}//end of if
	    	               		else
	    	               		{
	    	               			System.out.println("Element Not Found....");
	    	               		}//end of else
	    	               	     }//end of else
	    	               		 break;
	    	               	 case 3:
	    	               		 if(lt.isEmpty())
	    	               		 {
	    	               			 System.out.println("Set is Empty....");
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Element To Retrive :: ");
	    	               			 int check = sc.nextInt();
	    	               		if(lt.contains(check))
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
	    	               		if(lt.isEmpty())
	    	               		{
	    	               			System.out.println("Set is Empty....");
	    	               		}//end of if
	    	               		else
	    	               		{
	    	               			System.out.println("Enter the Index Value to Add :: ");
		    	               		int index1 = sc.nextInt();
		    	               		   if(index1>=0 && index1<lt.size())
		    	               		   {
		    	               			System.out.println("Enter the Element to be Add :: ");
		    	               			int ele1 = sc.nextInt();
		    	               			lt.add(index1, ele1);
		    	               			System.out.println("Element "+ele1+" Added Successfully....");
		    	               			System.out.println("Total Elements :: "+lt);
		    	               		   }//end of if
		    	               		   else
		    	               		   {
		    	               			   System.out.println("Invalid Index Value....");
		    	               		  }//end of else
	    	               		}//end of else
	    	               		 break;
	    	               	 case 5:
	    	               		 if(lt.isEmpty())
	    	               		 {
	    	               			 System.out.println("Set is Empty.....");
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Index Value to be Remove ::");
	    	               			 int index2 = sc.nextInt();
	    	               			 if(index2>=0 && index2<lt.size())
	    	               			 {
	    	               				 lt.remove(index2);
	    	               				 System.out.println("Element in "+index2+" Index Removed Succesfully.....");
	    	               				 System.out.println("Remaining Elements :: "+lt);
	    	               			 }//end of if
	    	               			 else
	    	               			 {
	    	               				 System.out.println("Invalid Index Value....");
	    	               			 }
	    	               		 }//end of else
	    	               		 break;
	    	               	 case 6:
	    	               		 if(lt.isEmpty())
	    	               		 {
	    	               			 System.out.println("Set is Empty....");
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Index Value to Get an Element :: ");
	    	               			 int index3 = sc.nextInt();
	    	               			 if(index3>=0 && index3<lt.size())
	    	               			 {
	    	               				 System.out.println(lt.get(index3));
	    	               			 }//end of if
	    	               			 else
	    	               			 {
	    	               				 System.out.println("Invalid index value...");
	    	               			 }//end of else
	    	               		 }//end of else
	    	               		 break;
	    	               	 case 7:
	    	               		 if(lt.isEmpty())
	    	               		 {
	    	               			 System.out.println("Set is Empty......");
	    	               		 }//end of if
	    	               		 else
	    	               		 {
	    	               			 System.out.println("Enter the Index Value to Replace an Element :: ");
	    	               			 int index4 = sc.nextInt();
	    	               			 if(index4>=0 && index4<lt.size())
	    	               			 {
	    	               				 System.out.println("Enter the Element to be Replaced :: ");
	    	               				 int ele2 = sc.nextInt();
	    	               				 lt.set(index4, ele2);
	    	               				 System.out.println("Element Replaced Successfully...."+ele2);
	    	               				 System.out.println("Total Elements :: "+lt);
	    	               			 }//end of if
	    	               			 else
	    	               			 {
	    	               				 System.out.println("Invalid Index Value....");
	    	               			 }//end of else
	    	               		 }//end of else
	    	               		 break;
	    	               	 case 8:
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
}//Class
