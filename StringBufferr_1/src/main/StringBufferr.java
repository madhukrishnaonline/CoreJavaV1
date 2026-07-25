package main;

import java.util.Scanner;

public class StringBufferr {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        while(true)
        {
            System.out.println("====choice====");
            System.out.println("1.append\n2.insert\n3.delete\n4.reverse\n5.ASCII Value\n6.exit");
            System.out.println("Enter the choice ::");
            int choice = Integer.parseInt(sc.nextLine());
            switch(choice)
            {
            case 1:
            	   System.out.println("Default Capacity :: "+sb.capacity());
            	   System.out.println("Length of Data:: "+sb.length());
            	   System.out.println("Data :: "+sb.toString());
            	   System.out.println("Enter the Data to Append ::");
            	   sb.append(sc.nextLine());
            	   System.out.println("Data :: "+sb.toString());
            	   System.out.println("Capacity :: "+sb.capacity());
            	   System.out.println("Length of Data:: "+sb.length());
            	break;
            case 2:
            	if(sb.length()>0)
            	{
            		System.out.println("Enter the index to insert data ::");
            		int index = Integer.parseInt(sc.nextLine());
            		if(index<sb.length())
            		{
            			System.out.println("Enter the Data to insert ::");
            			String data = sc.nextLine();
            			sb.insert(index, data);
            			System.out.println(sb.toString());
            		}//end of if
            		else
            		{
            			System.out.println("Invalid Index....");
            		}
            	}//end of if
            	else
            	{
            		System.out.println("StringBuffer is Empty...");
            	}
            	break;
            case 3:
            	if(sb.length()>0)
            	{
            		System.out.println("Enter the Starting index Value :: ");
            		int index1 = Integer.parseInt(sc.nextLine());
            		if(index1<sb.length())
            		{
            			System.out.println("Enter the Ending Index Value ::");
            			int index2 = Integer.parseInt(sc.nextLine());
            			if(index2>index1)
            			{
            				sb.delete(index1, index2);
            				System.out.println(sb.toString());
            			}//end of if
            			else
            			{
            				System.out.println("Invalid Ending Index Value...");
            			}
            		}//end of if
            		else
            		{
            			System.out.println("Invalid Starting Index Value...");
            		}
            	}//end of if
            	else
            	{
            		System.out.println("StringBuffer is Empty...");
            	}
            	break;
            case 4:
            	if(sb.length()>0)
            	{
            		System.out.println(sb.reverse());
            	}//end of if
            	else
            	{
            		System.out.println("Buffer is Empty...");
            	}
            	break;
            case 5:
                   if(sb.length()>0)
                   {
                	   System.out.println("Enter the Index to retrieve ASCII ::");
                	   int index3 = Integer.parseInt(sc.nextLine());
                	   if(index3<sb.length())
                	   {
                		   System.out.println(sb.codePointAt(index3));                
                	   }//end of if
                	   else
                	   {
                		   System.out.println("Invalid Index Value...");
                	   }
                   }//end of if
                   else
                   {
                	   System.out.println("Buffer is Empty...");
                   }
            	break;
            case 6:
            	System.out.println("Operations on StringBuffer has been stopped...");
            	System.exit(0);
            	break;
            	default:
            		System.out.println("Invalid Choice...");
            		break;
            }//end of switch
        }//end of loop
	}
}
