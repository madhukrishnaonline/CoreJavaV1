package test;

import java.util.Scanner;
import java.util.Stack;

public class StackClass {
   @SuppressWarnings("removal")
public static void main(String[] args) 
   {
	   Scanner sc = new Scanner(System.in);
	  Stack<String> sk = new Stack<String>();
	  while(true)
	  {
		  System.out.println("===Choice===");
		  System.out.println("1.push(e)\n2.pop()\n3.search(obj)\n4.peek()\n5.exit");
		  switch(new Integer(Integer.parseInt(sc.nextLine())))
		  {
		  case 1:
			  System.out.println("Enter the Element :: ");
			  sk.push(new String(sc.nextLine()));
			  System.out.println("Element Added Suceesfully...."+sk);
			  break;
		  case 2:
			  if(sk.isEmpty())
			  {
				  System.out.println("Stack is Empty...");
			  }
			  else
			  {
				  System.out.println("Elemtnt Removed :: "+sk.pop());
				  System.out.println("Remaining Elements :: "+sk);
			  }
			  break;
		  case 3:
			  if(sk.isEmpty())
			  {
				  System.out.println("Stack is Empty....");
			  }
			  else
			  {
				  System.out.println("Enter the element to be search :: ");
				  String ele = new String(sc.nextLine());
				  int pos = sk.search(ele);
				  if(pos>0)
				  {
					  System.out.println("Element Found At :: "+pos);
				  }
				  else
				  {
					  System.out.println("No element found...");
				  }
			  }
			  break;
		  case 4:
			  if(sk.isEmpty())
			  {
				  System.out.println("Stack is Empty....");
			  }
			  else
			  {
                 System.out.println("Peek Element :: "+sk.peek());				 
			  }
			  break;
		  case 5:
			  System.out.println("Program Terminated....");
			  System.exit(0);
			  break;
			  default:
				  System.out.println("Invalid Choice.....");
		  }//end of switch
	  }//end of loop
}
}
