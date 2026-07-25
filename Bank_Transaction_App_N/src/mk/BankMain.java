package mk;

import java.util.Scanner;

import test.CheckBalance;
import test.CheckPinNo;
import test.Deposit;
import test.WithDraw;

public class BankMain
{
	public static void main(String[] args) 
	{
       Scanner sc = new Scanner(System.in);
       int count=0;
       mk:
      while(true)
      {
    	  System.out.println("Enter the PinNo :: ");
          String pinNo = sc.nextLine();
          int len = pinNo.length();
          if(len==4)
          {
       	   CheckPinNo cp = new CheckPinNo();
       	   boolean bl = cp.checkPinNo(pinNo);
       	 if(bl)
     	   {
     		   System.out.println("Choice");
     		   System.out.println("1.WithDraw\n2.Deposit\n3.CheckBalance");
     		   switch(sc.nextInt())
     		   {
     		   case 1:
     			   System.out.println("Enter the Amount to be WithDraw :: ");
     			   int a1 = sc.nextInt();
     			   if(a1>0 && a1%100==0)
     			   {
     				   WithDraw wd = new WithDraw();
     				   wd.process(a1);
     			   }
     			   else
     			   {
     				   System.out.println("Invalid Amount....");
     			   }
     			   break mk;
     		   case 2:
     			 System.out.println("Enter the Amount to be Deposit :: ");
   			   int a2 = sc.nextInt();
   			   if(a2>0 && a2%100==0)
   			   {
   				   Deposit dp = new Deposit();
   				   dp.process(a2);
   			   }
   			   else
   			   {
   				   System.out.println("Invalid Amount....");
   			   }
     			   break mk;
     		   case 3:
     			   int amt = 0;
     			      CheckBalance cb = new CheckBalance();
     			      cb.process(amt);
     			   break mk;
     			   default:
     				   System.out.println("Invalid Choice....");
     		   }//end of switch
     	   }//end of if
     	   else
     	   {
     		   System.out.println("Invalid PinNo");
     		   count++;
     	   }
        }//end of if
          else
          {
       	     System.out.println("Invalid Pin No....");
       	     count++;
          }
          if(count==3)
          {
        	  System.out.println("Transaction Blocked...");
        	  break;
          }
      }//end of loop
       
	}
}
